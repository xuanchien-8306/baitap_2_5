package com.baitap_2_5.seed;

import com.baitap_2_5.model.Department;
import com.baitap_2_5.model.Employee;
import com.baitap_2_5.repository.DepartmentRepository;
import com.baitap_2_5.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final DepartmentRepository deptRepo;
    private final EmployeeRepository empRepo;

    public DataSeeder(DepartmentRepository deptRepo, EmployeeRepository empRepo) {
        this.deptRepo = deptRepo;
        this.empRepo = empRepo;
    }

    @Override
    public void run(String... args) {

        empRepo.deleteAll();
        deptRepo.deleteAll();

        Department it = deptRepo.save(
                new Department(null, "Công nghệ thông tin", "Tầng 5", null)
        );

        Department hr = deptRepo.save(
                new Department(null, "Nhân sự", "Tầng 2", null)
        );

        Department finance = deptRepo.save(
                new Department(null, "Tài chính", "Tầng 3", null)
        );

        Department marketing = deptRepo.save(
                new Department(null, "Marketing", "Tầng 4", null)
        );

        empRepo.save(new Employee(null, "Nguyễn Văn An", 25, "default.jpg", true, it));
        empRepo.save(new Employee(null, "Trần Thị Bình", 27, "default.jpg", true, hr));
        empRepo.save(new Employee(null, "Lê Minh Cường", 30, "default.jpg", true, finance));
        empRepo.save(new Employee(null, "Phạm Thu Hà", 24, "default.jpg", true, marketing));
        empRepo.save(new Employee(null, "Hoàng Đức Long", 32, "default.jpg", false, it));
        empRepo.save(new Employee(null, "Vũ Ngọc Mai", 28, "default.jpg", true, hr));
        empRepo.save(new Employee(null, "Đặng Quốc Bảo", 35, "default.jpg", true, finance));
        empRepo.save(new Employee(null, "Bùi Thanh Tùng", 29, "default.jpg", true, marketing));

    }
}