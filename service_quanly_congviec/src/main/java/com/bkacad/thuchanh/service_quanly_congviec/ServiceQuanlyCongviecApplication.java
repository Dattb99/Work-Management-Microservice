package com.bkacad.thuchanh.service_quanly_congviec;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.bkacad.thuchanh.service_quanly_congviec.client")
public class ServiceQuanlyCongviecApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceQuanlyCongviecApplication.class, args);
	}

}
