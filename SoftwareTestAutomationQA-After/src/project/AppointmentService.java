package project;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;

public class AppointmentService extends BaseService<Appointment> {
    private final NavigableMap<LocalDate, List<Appointment>> appointmentsByDate = new TreeMap<>();

    public void addNewAppointment(String id, LocalDate appointmentDate, String description) {
        Appointment appointmentToAdd = new Appointment(id, appointmentDate, description);
        super.addItem(appointmentToAdd.getAppointmentId(), appointmentToAdd);

        appointmentsByDate
            .computeIfAbsent(appointmentDate, k -> new ArrayList<>())
            .add(appointmentToAdd);
    }

    public void deleteAppointment(String id) {
        Appointment existing = super.getRequiredItem(id);
        super.deleteItem(id);

        LocalDate date = existing.getAppointmentDate();
        List<Appointment> sameDayAppointments = appointmentsByDate.get(date);
        if (sameDayAppointments != null) {
            sameDayAppointments.remove(existing);
            if (sameDayAppointments.isEmpty()) {
                appointmentsByDate.remove(date);
            }
        }
    }

    public List<Appointment> getAppointmentsInRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Invalid date range");
        }

        List<Appointment> results = new ArrayList<>();
        NavigableMap<LocalDate, List<Appointment>> rangeView =
                appointmentsByDate.subMap(startDate, true, endDate, true);

        for (List<Appointment> dailyList : rangeView.values()) {
            results.addAll(dailyList);
        }
        return Collections.unmodifiableList(results);
    }
}
