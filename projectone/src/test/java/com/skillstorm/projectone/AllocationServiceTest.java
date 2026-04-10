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

import com.skillstorm.projectone.enums.AllocationStatus;
import com.skillstorm.projectone.models.Allocation;
import com.skillstorm.projectone.models.Fund;
import com.skillstorm.projectone.models.Investor;
import com.skillstorm.projectone.models.User;
import com.skillstorm.projectone.repositories.AllocationRepository;
import com.skillstorm.projectone.repositories.FundRepository;
import com.skillstorm.projectone.repositories.InvestorRepository;
import com.skillstorm.projectone.repositories.UserRepository;
import com.skillstorm.projectone.services.AllocationService;

@ExtendWith(MockitoExtension.class)
public class AllocationServiceTest {

    @Mock
    private AllocationRepository repository;

    @Mock
    private FundRepository fundRepository;

    @Mock
    private InvestorRepository investorRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AllocationService service;

    private Allocation allocation;
    private Investor investor;
    private Fund fund;
    private User user;

    @BeforeEach
    public void setup() {
        investor = new Investor();
        investor.setInvestor_id(1);
        investor.setCountry("USA");

        fund = new Fund();
        fund.setFund_id(1);
        fund.setFund_name("Global Equity Fund");

        user = new User();
        user.setUserEmail("john.doe@test.com");
        user.setInvestor(investor);

        allocation = new Allocation();
        allocation.setId(1);
        allocation.setInvestor(investor);
        allocation.setFund(fund);
        allocation.setCommitedCapital(50000);
        allocation.setAllocationStatus(AllocationStatus.ACTIVE);
    }

    @Test
    public void testGetAllAllocations() {
        when(repository.findAll()).thenReturn(List.of(allocation));
        when(userRepository.findByInvestor(investor)).thenReturn(user);

        List<Allocation> result = service.getAllAllocations();

        assertEquals(1, result.size());
        assertEquals("john.doe@test.com", result.get(0).getInvestorEmail());
        assertEquals("Global Equity Fund", result.get(0).getFundName());
        verify(repository, times(1)).findAll();
    }

    @Test
    public void testGetAllocationById_Found() {
        when(repository.findById(1)).thenReturn(Optional.of(allocation));
        when(userRepository.findByInvestor(investor)).thenReturn(user);

        Allocation result = service.getAllocationById(1);

        assertNotNull(result);
        assertEquals(50000, result.getCommitedCapital());
        assertEquals("john.doe@test.com", result.getInvestorEmail());
    }

    @Test
    public void testGetAllocationById_NotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        Allocation result = service.getAllocationById(99);

        assertNull(result);
    }

    @Test
    public void testCreateAllocation() {
        when(repository.save(allocation)).thenReturn(allocation);

        Allocation result = service.createAllocation(allocation);

        assertNotNull(result);
        assertEquals(50000, result.getCommitedCapital());
        verify(repository, times(1)).save(allocation);
    }

    @Test
    public void testUpdateAllocation() {
        when(repository.save(any(Allocation.class))).thenReturn(allocation);

        Allocation result = service.updateAllocation(1, allocation);

        assertNotNull(result);
        assertEquals(1, result.getId());
        verify(repository, times(1)).save(allocation);
    }

    @Test
    public void testDeleteAllocation_Success() {
        when(repository.findById(1)).thenReturn(Optional.of(allocation));
        when(userRepository.findByInvestor(investor)).thenReturn(user);

        boolean result = service.deleteAllocation(1);

        assertTrue(result);
        verify(repository, times(1)).deleteById(1);
    }

    @Test
    public void testDeleteAllocation_NotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        boolean result = service.deleteAllocation(99);

        assertFalse(result);
        verify(repository, never()).deleteById(99);
    }

    @Test
    public void testPopulateTransientFields_SetsEmailAndFundName() {
        when(repository.findAll()).thenReturn(List.of(allocation));
        when(userRepository.findByInvestor(investor)).thenReturn(user);

        List<Allocation> result = service.getAllAllocations();

        assertEquals("john.doe@test.com", result.get(0).getInvestorEmail());
        assertEquals("Global Equity Fund", result.get(0).getFundName());
        assertEquals(1, result.get(0).getInvestorId());
    }
}
