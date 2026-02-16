package service.serviceImpl;

import dao.DepartmentDao;
import dao.daoImpl.DepartmentDaoImpl;
import model.Department;
import service.DepartmentService;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentDao dao = new DepartmentDaoImpl();

    public String add(Long hospitalId, Department t) {
        return dao.add(hospitalId, t);
    }

    public void removeById(Long id) {
        dao.removeById(id);
    }

    public String updateById(Long id, Department t) {
        return dao.updateById(id, t);
    }

    public List<Department> getAllDepartmentByHospital(Long id) {
        return dao.getAllDepartmentByHospital(id);
    }

    public Department findDepartmentByName(String name) {
        return dao.findDepartmentByName(name);
    }
}
