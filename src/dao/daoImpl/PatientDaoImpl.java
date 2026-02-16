package dao.daoImpl;

import dao.PatientDao;
import db.DataBase;
import model.Hospital;
import model.Patient;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PatientDaoImpl implements PatientDao {
    public String add(Long hospitalId, Patient p) {
        DataBase.hospitals.stream()
                .filter(h -> h.getId().equals(hospitalId))
                .findFirst().get().getPatients().add(p);
        return "Added";
    }

    public String addPatientsToHospital(Long id, List<Patient> patients) {
        DataBase.hospitals.stream()
                .filter(h -> h.getId().equals(id))
                .findFirst().get().getPatients().addAll(patients);
        return "Added";
    }

    public void removeById(Long id) {
        DataBase.hospitals.forEach(h ->
                h.getPatients().removeIf(p -> p.getId().equals(id)));
    }

    public String updateById(Long id, Patient p) {
        for (Hospital h : DataBase.hospitals)
            for (Patient pat : h.getPatients())
                if (pat.getId().equals(id)) {
                    pat.setAge(p.getAge());
                    return "Updated";
                }
        return "Not found";
    }

    public Patient getPatientById(Long id) {
        return DataBase.hospitals.stream()
                .flatMap(h -> h.getPatients().stream())
                .filter(p -> p.getId().equals(id))
                .findFirst().orElse(null);
    }

    public Map<Integer, Patient> getPatientByAge() {
        return DataBase.hospitals.stream()
                .flatMap(h -> h.getPatients().stream())
                .collect(Collectors.toMap(Patient::getAge, p -> p));
    }

    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        return DataBase.hospitals.stream()
                .flatMap(h -> h.getPatients().stream())
                .sorted(ascOrDesc.equals("asc")
                        ? Comparator.comparingInt(Patient::getAge)
                        : Comparator.comparingInt(Patient::getAge).reversed())
                .toList();
    }
}
