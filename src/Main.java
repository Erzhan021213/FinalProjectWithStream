import model.Department;
import model.Doctor;
import model.Hospital;
import model.Patient;
import service.DepartmentService;
import service.DoctorService;
import service.HospitalService;
import service.PatientService;
import service.serviceImpl.DepartmentServiceImpl;
import service.serviceImpl.DoctorServiceImpl;
import service.serviceImpl.HospitalServiceImpl;
import service.serviceImpl.PatientServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner sc = new Scanner(System.in);

    HospitalService hospitalService = new HospitalServiceImpl();
    DepartmentService departmentService = new DepartmentServiceImpl();
    DoctorService doctorService = new DoctorServiceImpl();
    PatientService patientService = new PatientServiceImpl();

    while (true) {
        System.out.println("""
                    1 Add hospital
                    2 Find hospital
                    3 Get all hospitals
                    4 Delete hospital
                    5 Get patients from hospital
                    6 Get hospitals by address

                    7 Add department
                    8 Get departments by hospital
                    9 Find department by name

                    10 Add doctor
                    11 Find doctor
                    12 Assign doctor to department
                    13 Get doctors by hospital
                    14 Get doctors by department

                    15 Add patient
                    16 Add patients to hospital
                    17 Find patient
                    18 Get patients by age
                    19 Sort patients by age

                    0 Exit
                    """);

        int cmd = sc.nextInt();
        sc.nextLine();

        switch (cmd) {

            case 1 -> {
                System.out.print("ID: ");
                Long id = sc.nextLong(); sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Address: ");
                String address = sc.nextLine();

                Hospital h = new Hospital();
                h.setId(id);
                h.setHospitalName(name);
                h.setAddress(address);

                System.out.println(hospitalService.addHospital(h));
            }

            case 2 -> {
                System.out.print("ID: ");
                System.out.println(hospitalService.findHospitalById(sc.nextLong()));
            }

            case 3 -> System.out.println(hospitalService.getAllHospital());

            case 4 -> {
                System.out.print("ID: ");
                System.out.println(hospitalService.deleteHospitalById(sc.nextLong()));
            }

            case 5 -> {
                System.out.print("Hospital ID: ");
                System.out.println(hospitalService.getAllPatientFromHospital(sc.nextLong()));
            }

            case 6 -> {
                System.out.print("Address: ");
                System.out.println(hospitalService.getAllHospitalByAddress(sc.nextLine()));
            }

            case 7 -> {
                System.out.print("Hospital ID: ");
                Long hid = sc.nextLong(); sc.nextLine();
                Department d = new Department();
                System.out.print("Department ID: ");
                d.setId(sc.nextLong()); sc.nextLine();
                System.out.print("Name: ");
                d.setDepartmentName(sc.nextLine());

                System.out.println(departmentService.add(hid, d));
            }

            case 8 -> {
                System.out.print("Hospital ID: ");
                System.out.println(departmentService.getAllDepartmentByHospital(sc.nextLong()));
            }

            case 9 -> {
                System.out.print("Name: ");
                System.out.println(departmentService.findDepartmentByName(sc.nextLine()));
            }

            case 10 -> {
                System.out.print("Hospital ID: ");
                Long hid = sc.nextLong(); sc.nextLine();
                Doctor d = new Doctor();
                System.out.print("Doctor ID: ");
                d.setId(sc.nextLong()); sc.nextLine();
                System.out.print("First: ");
                d.setFirstName(sc.nextLine());
                System.out.print("Last: ");
                d.setLastName(sc.nextLine());
                System.out.print("Exp: ");
                d.setExperienceYear(sc.nextInt());

                System.out.println(doctorService.add(hid, d));
            }

            case 11 -> {
                System.out.print("ID: ");
                System.out.println(doctorService.findDoctorById(sc.nextLong()));
            }

            case 12 -> {
                System.out.print("Department ID: ");
                Long depId = sc.nextLong();
                System.out.print("How many doctors? ");
                int n = sc.nextInt();
                List<Long> ids = new ArrayList<>();
                for (int i = 0; i < n; i++) ids.add(sc.nextLong());
                System.out.println(doctorService.assignDoctorToDepartment(depId, ids));
            }

            case 13 -> {
                System.out.print("Hospital ID: ");
                System.out.println(doctorService.getAllDoctorsByHospitalId(sc.nextLong()));
            }

            case 14 -> {
                System.out.print("Department ID: ");
                System.out.println(doctorService.getAllDoctorsByDepartmentId(sc.nextLong()));
            }

            case 15 -> {
                System.out.print("Hospital ID: ");
                Long hid = sc.nextLong(); sc.nextLine();
                Patient p = new Patient();
                System.out.print("Patient ID: ");
                p.setId(sc.nextLong()); sc.nextLine();
                System.out.print("Name: ");
                p.setFirstName(sc.nextLine());
                System.out.print("Age: ");
                p.setAge(sc.nextInt());

                System.out.println(patientService.add(hid, p));
            }

            case 16 -> {
                System.out.print("Hospital ID: ");
                Long hid = sc.nextLong();
                System.out.print("How many patients? ");
                int n = sc.nextInt();
                List<Patient> list = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    Patient p = new Patient();
                    p.setId(sc.nextLong());
                    p.setAge(sc.nextInt());
                    list.add(p);
                }
                System.out.println(patientService.addPatientsToHospital(hid, list));
            }

            case 17 -> {
                System.out.print("ID: ");
                System.out.println(patientService.getPatientById(sc.nextLong()));
            }

            case 18 -> System.out.println(patientService.getPatientByAge());

            case 19 -> {
                System.out.print("asc/desc: ");
                System.out.println(patientService.sortPatientsByAge(sc.nextLine()));
            }

            case 0 -> {
                System.out.println("Bye!");
                return;
            }

            default -> System.out.println("Wrong command!");
        }
    }
}
