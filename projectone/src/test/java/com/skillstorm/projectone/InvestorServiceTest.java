package com.skillstorm.projectone;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import com.skillstorm.projectone.enums.InvestorType;
import com.skillstorm.projectone.enums.RiskTolerance;
import com.skillstorm.projectone.enums.UserRole;
import com.skillstorm.projectone.models.Investor;
import com.skillstorm.projectone.models.User;
import com.skillstorm.projectone.repositories.InvestorRepository;
import com.skillstorm.projectone.repositories.UserRepository;
import com.skillstorm.projectone.services.InvestorService;

@ExtendWith(MockitoExtension.class)
public class InvestorServiceTest {

    @Mock
    private InvestorRepository repository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private InvestorService service;

    private Investor investor;
    private User user;

    @BeforeEach
    public void setup() {
        investor = new Investor();
        investor.setInvestor_id(1);
        investor.setCountry("USA");
        investor.setInvestor_type(InvestorType.INSTITUTIONAL);
        investor.setRisk_tolerance(RiskTolerance.CONSERVATIVE);
        investor.setTotal_invested(250000);
        investor.setUserEmail("john.doe@test.com");

        user = new User();
        user.setId(1);
        user.setUserEmail("john.doe@test.com");
        user.setUserRole(UserRole.USER);
        user.setInvestor(investor);
    }

    @Test
    public void testGetAllInvestors() {
        when(repository.findAll()).thenReturn(List.of(investor));
        when(userRepository.findByInvestor(investor)).thenReturn(user);

        List<Investor> result = service.getAllInvestors();

        assertEquals(1, result.size());
        assertEquals("john.doe@test.com", result.get(0).getUserEmail());
        verify(repository, times(1)).findAll();
    }

    @Test
    public void testGetInvestorById_Found() {
        when(repository.findById(1)).thenReturn(Optional.of(investor));
        when(userRepository.findByInvestor(investor)).thenReturn(user);

        Investor result = service.getInvestorById(1);

        assertNotNull(result);
        assertEquals("john.doe@test.com", result.getUserEmail());
    }

    @Test
    public void testGetInvestorById_NotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        Investor result = service.getInvestorById(99);

        assertNull(result);
    }

    @Test
    public void testCreateInvestor_AlsoCreatesUser() {
        when(repository.save(any(Investor.class))).thenReturn(investor);
        when(userRepository.save(any(User.class))).thenReturn(user);

        Investor result = service.createInvestor(investor);

        assertNotNull(result);
        // Verify both investor AND user were saved
        verify(repository, times(1)).save(any(Investor.class));
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    public void testCreateInvestor_UserEmailMatchesInvestorEmail() {
        when(repository.save(any(Investor.class))).thenReturn(investor);
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User savedUser = invocation.getArgument(0);
            assertEquals("john.doe@test.com", savedUser.getUserEmail());
            return savedUser;
        });

        service.createInvestor(investor);

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    public void testUpdateInvestor() {
        when(repository.save(any(Investor.class))).thenReturn(investor);

        Investor result = service.updateInvestor(1, investor);

        assertNotNull(result);
        assertEquals(1, result.getInvestor_id());
        verify(repository, times(1)).save(investor);
    }

    @Test
    public void testDeleteInvestor_Success() {
        when(repository.findById(1)).thenReturn(Optional.of(investor));

        assertDoesNotThrow(() -> service.deleteInvestor(1));
        verify(repository, times(1)).delete(investor);
    }

    @Test
    public void testDeleteInvestor_NotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> service.deleteInvestor(99));
        verify(repository, never()).delete(any(Investor.class));
    }
}