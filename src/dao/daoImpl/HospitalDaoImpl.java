package dao.daoImpl;

import dao.HospitalDao;
import db.DataBase;
import model.Hospital;
import model.Patient;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HospitalDaoImpl implements HospitalDao {
    @Override
    public String addHospital(Hospital hospital) {
        DataBase.hospitals.add(hospital);
        return "Hospital added!";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        return DataBase.hospitals.stream()
                .filter(h -> h.getId().equals(id))
                .findFirst().orElse(null);
    }

    @Override
    public List<Hospital> getAllHospital() {
        return DataBase.hospitals;
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        return findHospitalById(id).getPatients();
    }

    @Override
    public String deleteHospitalById(Long id) {
        DataBase.hospitals.removeIf(h -> h.getId().equals(id));
        return "Hospital deleted!";
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        return DataBase.hospitals.stream()
                .filter(h -> h.getAddress().equalsIgnoreCase(address))
                .collect(Collectors.toMap(Hospital::getHospitalName, h -> h));
    }
}
