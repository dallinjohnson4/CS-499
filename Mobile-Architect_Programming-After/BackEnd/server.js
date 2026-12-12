const express = require('express');
const sqlite3 = require('sqlite3').verbose();
const bcrypt = require('bcryptjs');
const cors = require('cors');

const app = express();
const PORT = 3000;

app.use(cors());
app.use(express.json());

// Initialize local SQLite database file
const db = new sqlite3.Database('./database.sqlite', (err) => {
  if (err) console.error('Database error:', err.message);
  else console.log('Connected to local SQLite database.');
});

// Create Users and WeightLogs tables automatically
db.serialize(() => {
  db.run(`
    CREATE TABLE IF NOT EXISTS users (
      id INTEGER PRIMARY KEY AUTOINCREMENT,
      email TEXT UNIQUE NOT NULL,
      password TEXT NOT NULL,
      goal_weight REAL DEFAULT 0
    )
  `);

  db.run(`
    CREATE TABLE IF NOT EXISTS weight_logs (
      id INTEGER PRIMARY KEY AUTOINCREMENT,
      user_id INTEGER NOT NULL,
      weight REAL NOT NULL,
      date TEXT NOT NULL,
      FOREIGN KEY (user_id) REFERENCES users(id)
    )
  `);
});

// 1. REGISTER USER
app.post('/api/auth/register', async (req, res) => {
  const { email, password, goalWeight } = req.body;
  if (!email || !password) return res.status(400).json({ error: 'Email and password required' });

  const hashedPassword = await bcrypt.hash(password, 10);
  const query = `INSERT INTO users (email, password, goal_weight) VALUES (?, ?, ?)`;

  db.run(query, [email, hashedPassword, goalWeight || 0], function (err) {
    if (err) return res.status(400).json({ error: 'User already exists' });
    res.status(201).json({ userId: this.lastID, email, goalWeight: goalWeight || 0 });
  });
});

// 2. LOGIN USER
app.post('/api/auth/login', (req, res) => {
  const { email, password } = req.body;
  db.get(`SELECT * FROM users WHERE email = ?`, [email], async (err, user) => {
    if (err || !user) return res.status(401).json({ error: 'Invalid credentials' });

    const isMatch = await bcrypt.compare(password, user.password);
    if (!isMatch) return res.status(401).json({ error: 'Invalid credentials' });

    res.json({
      userId: user.id,
      email: user.email,
      goalWeight: user.goal_weight
    });
  });
});

// 3. GET ALL WEIGHT LOGS FOR A USER
app.get('/api/weights/:userId', (req, res) => {
  const { userId } = req.params;
  db.all(
    `SELECT id, weight, date FROM weight_logs WHERE user_id = ? ORDER BY id DESC`,
    [userId],
    (err, rows) => {
      if (err) return res.status(500).json({ error: err.message });
      res.json(rows);
    }
  );
});

// 4. ADD NEW WEIGH-IN
app.post('/api/weights', (req, res) => {
  const { userId, weight, date } = req.body;
  if (!userId || !weight) return res.status(400).json({ error: 'userId and weight required' });

  const entryDate = date || new Date().toLocaleDateString('en-US');
  const query = `INSERT INTO weight_logs (user_id, weight, date) VALUES (?, ?, ?)`;

  db.run(query, [userId, weight, entryDate], function (err) {
    if (err) return res.status(500).json({ error: err.message });
    res.status(201).json({ id: this.lastID, userId, weight, date: entryDate });
  });
});

// 5. UPDATE GOAL WEIGHT
app.put('/api/users/:userId/goal', (req, res) => {
  const { userId } = req.params;
  const { goalWeight } = req.body;

  db.run(`UPDATE users SET goal_weight = ? WHERE id = ?`, [goalWeight, userId], function (err) {
    if (err) return res.status(500).json({ error: err.message });
    res.json({ userId, goalWeight });
  });
});

// 6. DELETE A WEIGHT LOG
app.delete('/api/weights/:logId', (req, res) => {
  const { logId } = req.params;
  db.run(`DELETE FROM weight_logs WHERE id = ?`, [logId], function (err) {
    if (err) return res.status(500).json({ error: err.message });
    res.json({ deletedId: logId });
  });
});

// 7. UPDATE A WEIGHT LOG
app.put('/api/weights/:logId', (req, res) => {
  const { logId } = req.params;
  const { weight } = req.body;
  db.run(`UPDATE weight_logs SET weight = ? WHERE id = ?`, [weight, logId], function (err) {
    if (err) return res.status(500).json({ error: err.message });
    res.json({ id: logId, weight });
  });
});

app.listen(PORT, () => {
  console.log(`Server running at http://localhost:${PORT}`);
});
