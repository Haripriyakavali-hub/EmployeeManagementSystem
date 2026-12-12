package com.example.employeemanagement;

import com.example.employeemanagement.config.DataInitializer;
import com.example.employeemanagement.config.RequiredEnvironment;
import com.example.employeemanagement.dto.UserRegistrationDTO;
import com.example.employeemanagement.entity.Role;
import com.example.employeemanagement.entity.User;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.repository.RoleRepository;
import com.example.employeemanagement.repository.UserRepository;
import com.example.employeemanagement.service.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.MockMakers;
import org.springframework.beans.MutablePropertyValues;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.validation.DataBinder;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AccountSecurityTests {

    private final RoleRepository roles = repository(RoleRepository.class);
    private final UserRepository users = repository(UserRepository.class);
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    private static <T> T repository(Class<T> type) {
        return mock(type, withSettings().mockMaker(MockMakers.PROXY));
    }

    @Test
    void registrationCannotGrantAdministrativeAccess() {
        Role employee = new Role(1L, "ROLE_EMPLOYEE");
        when(roles.findByName("ROLE_EMPLOYEE")).thenReturn(Optional.of(employee));
        when(users.save(any(User.class))).thenAnswer(call -> call.getArgument(0));

        UserRegistrationDTO form = new UserRegistrationDTO();
        form.setUsername("newEmployee");
        form.setPassword(UUID.randomUUID().toString());
        new DataBinder(form).bind(new MutablePropertyValues().add("role", "ROLE_ADMIN"));

        User saved = new UserServiceImpl(users, roles, encoder).registerUser(form);
        assertEquals(Set.of(employee), saved.getRoles());
        assertTrue(encoder.matches(form.getPassword(), saved.getPassword()));
    }

    @Test
    void restartLeavesExistingAccountsUnchanged() throws Exception {
        DepartmentRepository departments = repository(DepartmentRepository.class);
        when(departments.count()).thenReturn(1L);
        when(users.count()).thenReturn(2L);
        when(roles.findByName(anyString())).thenAnswer(call ->
                Optional.of(new Role(call.getArgument(0, String.class))));

        new DataInitializer(roles, users, departments, repository(EmployeeRepository.class), encoder).run();

        verify(users).count();
        verifyNoMoreInteractions(users);
    }

    @Test
    void missingEnvironmentVariableReportsOnlyItsName() {
        String name = "EMS_MISSING_" + UUID.randomUUID();
        IllegalStateException error = assertThrows(IllegalStateException.class,
                () -> RequiredEnvironment.get(name));
        assertEquals("Set the required environment variable " + name + " before startup.", error.getMessage());
    }
}
