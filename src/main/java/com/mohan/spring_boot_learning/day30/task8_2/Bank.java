package com.mohan.spring_boot_learning.day30.task8_2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


@Component("bankDetails")
@PropertySource("classpath:com/mohan/spring_boot_learning/day30/task8_2/bank.properties")
@Scope("prototype")
public class Bank {
	private String bankName;
	private static String branchName;
	private static String IFSC;
	private String branchLocation;
	
	
	public String getBankName() {
		return bankName;
	}
	@Value("${setBankName}")
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getBranchName() {
		return branchName;
	}
	@Value("${setBranchName}")
	public void setBranchName(String branchName) {
		Bank.branchName = branchName;
	}
	public String getIFSC() {
		return IFSC;
	}
	@Value("${setIFSC}")
	public void setIFSC(String iFSC) {
		Bank.IFSC = iFSC;
	}
	public String getBranchLocation() {
		return branchLocation;
	}
	@Value("${setBranchLocation}")
	public void setBranchLocation(String branchLocation) {
		this.branchLocation = branchLocation;
	}
	
	public void bankDetails() {
		System.out.println("Bank Name: "+bankName);
		System.out.println("Branch Name: "+branchName);
		System.out.println("IFSC Code: "+IFSC);
		System.out.println("Branch Location: "+branchLocation);
	}
	
}
