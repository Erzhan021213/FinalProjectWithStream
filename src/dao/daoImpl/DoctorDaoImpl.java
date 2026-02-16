package dao.daoImpl;

import dao.DoctorDao;
import db.DataBase;
import model.Department;
import model.Doctor;
import model.Hospital;

import java.util.List;

public class DoctorDaoImpl implements DoctorDao {
    public String add(Long hospitalId, Doctor d) {
        DataBase.hospitals.stream()
                .filter(h -> h.getId().equals(hospitalId))
                .findFirst().get().getDoctors().add(d);
        return "Added";
    }

    public void removeById(Long id) {
        DataBase.hospitals.forEach(h ->
                h.getDoctors().removeIf(d -> d.getId().equals(id)));
    }

    public String updateById(Long id, Doctor d) {
        for (Hospital h : DataBase.hospitals)
            for (Doctor doc : h.getDoctors())
                if (doc.getId().equals(id)) {
                    doc.setFirstName(d.getFirstName());
                    return "Updated";
                }
        return "Not found";
    }

    public Doctor findDoctorById(Long id) {
        return DataBase.hospitals.stream()
                .flatMap(h -> h.getDoctors().stream())
                .filter(d -> d.getId().equals(id))
                .findFirst().orElse(null);
    }

    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        for (Hospital h : DataBase.hospitals)
            for (Department d : h.getDepartments())
                if (d.getId().equals(departmentId)) {
                    List<Doctor> docs = h.getDoctors().stream()
                            .filter(doc -> doctorsId.contains(doc.getId()))
                            .toList();
                    d.getDoctors().addAll(docs);
                    return "Assigned";
                }
        return "Not found";
    }

    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        return DataBase.hospitals.stream()
                .filter(h -> h.getId().equals(id))
                .findFirst().get().getDoctors();
    }

    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        return DataBase.hospitals.stream()
                .flatMap(h -> h.getDepartments().stream())
                .filter(d -> d.getId().equals(id))
                .findFirst().get().getDoctors();
    }
}
