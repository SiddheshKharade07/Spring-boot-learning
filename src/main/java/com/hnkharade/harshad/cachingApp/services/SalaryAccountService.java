package com.hnkharade.harshad.cachingApp.services;

import com.hnkharade.harshad.cachingApp.entities.Employee;
import com.hnkharade.harshad.cachingApp.entities.SalaryAccount;

public interface SalaryAccountService {

    public void createAccount(Employee employee);

    SalaryAccount incrementBalance(Long accountId);
}
