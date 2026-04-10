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

import com.skillstorm.projectone.enums.FundStatus;
import com.skillstorm.projectone.enums.FundType;
import com.skillstorm.projectone.models.Fund;
import com.skillstorm.projectone.repositories.FundRepository;
import com.skillstorm.projectone.services.FundService;

@ExtendWith(MockitoExtension.class)
public class FundServiceTest {

    @Mock
    private FundRepository repository;

    @InjectMocks
    private FundService service;

    private Fund fund;

    @BeforeEach
    public void setup() {
        fund = new Fund();
        fund.setFund_id(1);
        fund.setFund_name("Global Equity Fund");
        fund.setFundType(FundType.ETF);
        fund.setFundStatus(FundStatus.OPEN);
        fund.setTargetCapital(1000000);
        fund.setCurrencyCode("USD");
    }

    @Test
    public void testGetAllFunds() {
        when(repository.findAll()).thenReturn(List.of(fund));

        List<Fund> result = service.getAllFunds();

        assertEquals(1, result.size());
        assertEquals("Global Equity Fund", result.get(0).getFund_name());
        verify(repository, times(1)).findAll();
    }

    @Test
    public void testGetFundById_Found() {
        when(repository.findById(1)).thenReturn(Optional.of(fund));

        Fund result = service.getFundById(1);

        assertNotNull(result);
        assertEquals("Global Equity Fund", result.getFund_name());
    }

    @Test
    public void testGetFundById_NotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        Fund result = service.getFundById(99);

        assertNull(result);
    }

    @Test
    public void testGetFundByName_Found() {
        when(repository.findByFundNameContainingIgnoreCase("global")).thenReturn(List.of(fund));

        List<Fund> result = service.getFundByName("global");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Global Equity Fund", result.get(0).getFund_name());
    }

    @Test
    public void testGetFundByName_NotFound() {
        when(repository.findByFundNameContainingIgnoreCase("unknown")).thenReturn(List.of());

        List<Fund> result = service.getFundByName("unknown");

        assertNull(result);
    }

    @Test
    public void testCreateFund() {
        when(repository.save(fund)).thenReturn(fund);

        Fund result = service.createFund(fund);

        assertNotNull(result);
        assertEquals("Global Equity Fund", result.getFund_name());
        verify(repository, times(1)).save(fund);
    }

    @Test
    public void testUpdateFund() {
        when(repository.save(any(Fund.class))).thenReturn(fund);

        Fund result = service.updateFund(1, fund);

        assertNotNull(result);
        assertEquals(1, result.getFund_id());
        verify(repository, times(1)).save(fund);
    }

    @Test
    public void testDeleteFund_Success() {
        when(repository.findById(1)).thenReturn(Optional.of(fund));

        boolean result = service.deleteFund(1);

        assertTrue(result);
        verify(repository, times(1)).deleteById(1);
    }

    @Test
    public void testDeleteFund_NotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        boolean result = service.deleteFund(99);

        assertFalse(result);
        verify(repository, never()).deleteById(99);
    }
}