package service.serviceImpl;

import dao.HospitalDao;
import dao.daoImpl.HospitalDaoImpl;
import model.Hospital;
import model.Patient;
import service.HospitalService;

import java.util.List;
import java.util.Map;

public class HospitalServiceImpl implements HospitalService {
    private final HospitalDao dao = new HospitalDaoImpl();

    public String addHospital(Hospital hospital) {
        return dao.addHospital(hospital);
    }

    public Hospital findHospitalById(Long id) {
        return dao.findHospitalById(id);
    }

    public List<Hospital> getAllHospital() {
        return dao.getAllHospital();
    }

    public List<Patient> getAllPatientFromHospital(Long id) {
        return dao.getAllPatientFromHospital(id);
    }

    public String deleteHospitalById(Long id) {
        return dao.deleteHospitalById(id);
    }

    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        return dao.getAllHospitalByAddress(address);
    }
}
