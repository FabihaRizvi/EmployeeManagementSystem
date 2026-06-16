package com.fabiha.ems.config;

import com.fabiha.ems.model.*;
import com.fabiha.ems.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DatabaseSeeder {

    @Bean
    CommandLineRunner initDatabase(
            DepartmentRepository departmentRepository,
            RoleRepository roleRepository,
            EmployeeRepository employeeRepository,
            LeaveTypeRepository leaveTypeRepository,
            AssetRepository assetRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {
            System.out.println("Checking and Seeding database safely...");

            if (userRepository.findByEmail("admin@ems.com").isEmpty()) {
                User admin = new User();
                admin.setEmail("admin@ems.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole("ADMIN");
                admin.setPermissions(java.util.Set.of(
                    "CAN_VIEW_EMPLOYEE", "CAN_CREATE_EMPLOYEE", "CAN_UPDATE_EMPLOYEE", "CAN_DELETE_EMPLOYEE", 
                    "CAN_MANAGE_LEAVE", "CAN_VIEW_ATTENDANCE", "CAN_ASSIGN_ASSETS"
                ));
                userRepository.save(admin);
            }

            Department itDept = departmentRepository.findAll().stream()
                    .filter(d -> d.getName().equals("IT Department"))
                    .findFirst()
                    .orElseGet(() -> {
                        Department d = new Department();
                        d.setName("IT Department");
                        d.setDescription("Information Technology and Development");
                        return departmentRepository.save(d);
                    });

            Department hrDept = departmentRepository.findAll().stream()
                    .filter(d -> d.getName().equals("Human Resources"))
                    .findFirst()
                    .orElseGet(() -> {
                        Department d = new Department();
                        d.setName("Human Resources");
                        d.setDescription("HR and Administration");
                        return departmentRepository.save(d);
                    });

            Role itManagerRole = roleRepository.findAll().stream()
                    .filter(r -> r.getRoleName().equals("Manager"))
                    .findFirst()
                    .orElseGet(() -> {
                        Role r = new Role();
                        r.setRoleName("Manager");
                        r.setDescription("Oversees IT operations and staff");
                        r.setDepartment(itDept);
                        return roleRepository.save(r);
                    });

            Role devRole = roleRepository.findAll().stream()
                    .filter(r -> r.getRoleName().equals("Software Developer"))
                    .findFirst()
                    .orElseGet(() -> {
                        Role r = new Role();
                        r.setRoleName("Software Developer");
                        r.setDescription("Develops and maintains software applications");
                        r.setDepartment(itDept);
                        return roleRepository.save(r);
                    });

            Role hrAdminRole = roleRepository.findAll().stream()
                    .filter(r -> r.getRoleName().equals("HR Administrator"))
                    .findFirst()
                    .orElseGet(() -> {
                        Role r = new Role();
                        r.setRoleName("HR Administrator");
                        r.setDescription("Handles human resources and admin tasks");
                        r.setDepartment(hrDept);
                        return roleRepository.save(r);
                    });

            Employee manager = employeeRepository.findAll().stream()
                    .filter(e -> "manager@ems.com".equals(e.getEmail()))
                    .findFirst()
                    .orElseGet(() -> {
                        Employee e = new Employee();
                        e.setFirstName("Sarah");
                        e.setLastName("Connor");
                        e.setEmail("manager@ems.com");
                        e.setCnic("11111-1111111-1");
                        e.setPhone("03001111111");
                        e.setEmploymentType("Full-Time");
                        e.setJoiningDate(LocalDate.of(2020, 1, 15));
                        e.setStatus("Active");
                        e.setAddress("100 Tech Park Avenue");
                        e.setDateOfBirth(LocalDate.of(1985, 8, 12));
                        e.setGender("Female");
                        e.setDepartment(itDept);
                        e.setRole(itManagerRole);
                        return employeeRepository.save(e);
                    });

            Employee hrAdmin = employeeRepository.findAll().stream()
                    .filter(e -> "hr@ems.com".equals(e.getEmail()))
                    .findFirst()
                    .orElseGet(() -> {
                        Employee e = new Employee();
                        e.setFirstName("John");
                        e.setLastName("Smith");
                        e.setEmail("hr@ems.com");
                        e.setCnic("22222-2222222-2");
                        e.setPhone("03002222222");
                        e.setEmploymentType("Full-Time");
                        e.setJoiningDate(LocalDate.of(2021, 3, 10));
                        e.setStatus("Active");
                        e.setAddress("200 HR Boulevard Block C");
                        e.setDateOfBirth(LocalDate.of(1988, 11, 5));
                        e.setGender("Male");
                        e.setDepartment(hrDept);
                        e.setRole(hrAdminRole);
                        e.setManager(manager);
                        return employeeRepository.save(e);
                    });

            Employee developer = employeeRepository.findAll().stream()
                    .filter(e -> "fabiha@ems.com".equals(e.getEmail()))
                    .findFirst()
                    .orElseGet(() -> {
                        Employee e = new Employee();
                        e.setFirstName("Fabiha");
                        e.setLastName("Rizvi");
                        e.setEmail("fabiha@ems.com");
                        e.setCnic("33333-3333333-3");
                        e.setPhone("03003333333");
                        e.setEmploymentType("Full-Time");
                        e.setJoiningDate(LocalDate.of(2022, 6, 1));
                        e.setStatus("Active");
                        e.setAddress("300 Developer Lane Phase 2");
                        e.setDateOfBirth(LocalDate.of(1995, 2, 25));
                        e.setGender("Female");
                        e.setDepartment(itDept);
                        e.setRole(devRole);
                        return employeeRepository.save(e);
                    });

            if (leaveTypeRepository.findAll().stream().noneMatch(l -> "Annual Leave".equals(l.getName()))) {
                LeaveType annualLeave = new LeaveType();
                annualLeave.setName("Annual Leave");
                annualLeave.setMaxDays(14);
                annualLeave.setDescription("Standard Annual Quota");
                leaveTypeRepository.save(annualLeave);
            }

            if (leaveTypeRepository.findAll().stream().noneMatch(l -> "Sick Leave".equals(l.getName()))) {
                LeaveType sickLeave = new LeaveType();
                sickLeave.setName("Sick Leave");
                sickLeave.setMaxDays(8);
                sickLeave.setDescription("Medical and Sick leaves");
                leaveTypeRepository.save(sickLeave);
            }

            if (assetRepository.findAll().stream().noneMatch(a -> "Dell XPS 15".equals(a.getAssetName()))) {
                Asset laptop = new Asset();
                laptop.setAssetName("Dell XPS 15");
                laptop.setCategory("Laptop");
                laptop.setStatus("Available");
                assetRepository.save(laptop);
            }

            if (assetRepository.findAll().stream().noneMatch(a -> "iPhone 14".equals(a.getAssetName()))) {
                Asset phone = new Asset();
                phone.setAssetName("iPhone 14");
                phone.setCategory("Mobile");
                phone.setStatus("Available");
                assetRepository.save(phone);
            }

            System.out.println("Database seamlessly seeded with setup data! No duplicates.");
        };
    }
}
