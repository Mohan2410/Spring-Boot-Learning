package com.mohan.spring_boot_learning.day30.task8_3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("configurationDetails")
@PropertySource("classpath:com/mohan/spring_boot_learning/day30/task8_3/application.properties")
@Scope("prototype")
public class ApplicationDetails {
	private String applicationName;
	private double version;
	private double serverPort;
	private String applicationEnvironment;
	private String developerName;
	
	public String getApplicationName() {
		return applicationName;
	}
	@Value("@{applicationName}")
	public void setApplicationName(String applicationName) {
		this.applicationName = applicationName;
	}
	public double getVersion() {
		return version;
	}
	@Value("${version}")
	public void setVersion(double version) {
		this.version = version;
	}
	public double getServerPort() {
		return serverPort;
	}
	@Value("${serverPort}")
	public void setServerPort(double serverPort) {
		this.serverPort = serverPort;
	}
	public String getApplicationEnvironment() {
		return applicationEnvironment;
	}
	@Value("${applicationEnvironment")
	public void setApplicationEnvironment(String applicationEnvironment) {
		this.applicationEnvironment = applicationEnvironment;
	}
	public String getDeveloperName() {
		return developerName;
	}
	@Value("{developerName}")
	public void setDeveloperName(String developerName) {
		this.developerName = developerName;
	}
	
	@Override
	public String toString() {
		return "ApplicationDetails [applicationName=" + applicationName + ", version=" + version + ", serverPort="
				+ serverPort + ", applicationEnvironment=" + applicationEnvironment + ", developerName=" + developerName
				+ "]";
	}
	
	
}
