package com.baitap_2_5.controller;

import com.baitap_2_5.model.Employee;
import com.baitap_2_5.repository.DepartmentRepository;
import com.baitap_2_5.repository.EmployeeRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeRepository empRepo;
    private final DepartmentRepository deptRepo;

    public EmployeeController(EmployeeRepository empRepo, DepartmentRepository deptRepo) {
        this.empRepo = empRepo;
        this.deptRepo = deptRepo;
    }

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "") String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "name") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            Model model) {

        int size = 5;
        page = Math.max(page, 0);

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortField).ascending() : Sort.by(sortField).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Employee> employeePage;
        if (search.isEmpty()) {
            employeePage = empRepo.findAll(pageable);
        } else {
            employeePage = empRepo.findByNameContainingIgnoreCase(search, pageable);
        }

        model.addAttribute("employeePage", employeePage);
        model.addAttribute("currentPage", page);
        model.addAttribute("search", search);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");

        return "employees/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", deptRepo.findAll());
        return "employees/add";
    }

    @PostMapping("/add")
    public String saveEmployee(@ModelAttribute Employee employee, @RequestParam("file") MultipartFile file) {
        try {
            if (!file.isEmpty()) {
                String fileName = file.getOriginalFilename();
                Path path = Paths.get("uploads/" + fileName);
                Files.createDirectories(path.getParent());
                Files.write(path, file.getBytes());
                employee.setAvatar(fileName);
            } else {
                employee.setAvatar("default.jpg");
            }
            empRepo.save(employee);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "redirect:/employees";
    }
}