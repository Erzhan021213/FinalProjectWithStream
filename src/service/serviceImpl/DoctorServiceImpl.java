package service.serviceImpl;

import dao.DoctorDao;
import dao.daoImpl.DoctorDaoImpl;
import model.Doctor;
import service.DoctorService;

import java.util.List;

public class DoctorServiceImpl implements DoctorService {
    private final DoctorDao dao = new DoctorDaoImpl();

    public String add(Long hospitalId, Doctor t) {
        return dao.add(hospitalId, t);
    }

    public void removeById(Long id) {
        dao.removeById(id);
    }

    public String updateById(Long id, Doctor t) {
        return dao.updateById(id, t);
    }

    public Doctor findDoctorById(Long id) {
        return dao.findDoctorById(id);
    }

    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        return dao.assignDoctorToDepartment(departmentId, doctorsId);
    }

    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        return dao.getAllDoctorsByHospitalId(id);
    }

    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        return dao.getAllDoctorsByDepartmentId(id);
    }
}
