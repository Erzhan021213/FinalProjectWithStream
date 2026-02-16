package dao;

import model.Doctor;

import javax.print.Doc;
import java.util.List;

public interface DoctorDao extends GenericDao<Doctor> {
    Doctor findDoctorById(Long id);
    String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId);
    List<Doctor> getAllDoctorsByHospitalId(Long id);
    List<Doctor> getAllDoctorsByDepartmentId(Long id);
}
