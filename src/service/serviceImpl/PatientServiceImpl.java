package service.serviceImpl;

import dao.PatientDao;
import dao.daoImpl.PatientDaoImpl;
import model.Patient;
import service.PatientService;

import java.util.List;
import java.util.Map;

public class PatientServiceImpl implements PatientService {
    private final PatientDao dao = new PatientDaoImpl();

    public String add(Long hospitalId, Patient t) {
        return dao.add(hospitalId, t);
    }

    public void removeById(Long id) {
        dao.removeById(id);
    }

    public String updateById(Long id, Patient t) {
        return dao.updateById(id, t);
    }

    public String addPatientsToHospital(Long id, List<Patient> patients) {
        return dao.addPatientsToHospital(id, patients);
    }

    public Patient getPatientById(Long id) {
        return dao.getPatientById(id);
    }

    public Map<Integer, Patient> getPatientByAge() {
        return dao.getPatientByAge();
    }

    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        return dao.sortPatientsByAge(ascOrDesc);
    }
}
