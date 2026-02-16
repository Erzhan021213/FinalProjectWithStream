package dao.daoImpl;

import dao.DepartmentDao;
import db.DataBase;
import model.Department;
import model.Hospital;

import java.util.List;

public class DepartmentDaoImpl implements DepartmentDao {
    public String add(Long hospitalId, Department d) {
        DataBase.hospitals.stream()
                .filter(h -> h.getId().equals(hospitalId))
                .findFirst().get().getDepartments().add(d);
        return "Added";
    }

    public void removeById(Long id) {
        DataBase.hospitals.forEach(h ->
                h.getDepartments().removeIf(d -> d.getId().equals(id)));
    }

    public String updateById(Long id, Department d) {
        for (Hospital h : DataBase.hospitals)
            for (Department dep : h.getDepartments())
                if (dep.getId().equals(id)) {
                    dep.setDepartmentName(d.getDepartmentName());
                    return "Updated";
                }
        return "Not found";
    }

    public List<Department> getAllDepartmentByHospital(Long id) {
        return DataBase.hospitals.stream()
                .filter(h -> h.getId().equals(id))
                .findFirst().get().getDepartments();
    }

    public Department findDepartmentByName(String name) {
        return DataBase.hospitals.stream()
                .flatMap(h -> h.getDepartments().stream())
                .filter(d -> d.getDepartmentName().equalsIgnoreCase(name))
                .findFirst().orElse(null);
    }
}
