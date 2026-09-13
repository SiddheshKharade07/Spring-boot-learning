package com.hnkharade.harshad.cachingApp.services.impl;

import com.hnkharade.harshad.cachingApp.entities.Employee;
import com.hnkharade.harshad.cachingApp.entities.SalaryAccount;
import com.hnkharade.harshad.cachingApp.exceptions.ResourceNotFoundException;
import com.hnkharade.harshad.cachingApp.repositories.SalaryAccountRepository;
import com.hnkharade.harshad.cachingApp.services.SalaryAccountService;
import com.zaxxer.hikari.util.IsolationLevel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(propagation = Propagation.REQUIRES_NEW)
public class SalaryAccountServiceImpl implements SalaryAccountService {

    private final SalaryAccountRepository salaryAccountRepository;

    @Override
    public void createAccount(Employee employee) {

        if(employee.getName().equals("atharv")) throw new RuntimeException("Atharv is not allowed");

        SalaryAccount salaryAccount = SalaryAccount.builder()
                .employee(employee)
                .balance(BigDecimal.ZERO)
                .build();

        salaryAccountRepository.save(salaryAccount);
    }

    @Override
    @Transactional(isolation = Isolation.SERIALIZABLE)
    public SalaryAccount incrementBalance(Long accountId) {

        SalaryAccount salaryAccount = salaryAccountRepository.findById(accountId).orElseThrow(() -> {
            log.error("Account not found with id: {}", accountId);
            return new ResourceNotFoundException("Account not found with id: " + accountId);
        });

        BigDecimal prevBalance = salaryAccount.getBalance();
        BigDecimal newBalance = prevBalance.add(BigDecimal.valueOf(1L));

        salaryAccount.setBalance(newBalance);

        return salaryAccountRepository.save(salaryAccount);
    }
}
