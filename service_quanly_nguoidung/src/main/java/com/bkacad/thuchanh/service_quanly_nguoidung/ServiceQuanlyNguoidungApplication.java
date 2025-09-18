package com.bkacad.thuchanh.service_quanly_nguoidung;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients; // nhớ import cái này


@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.bkacad.thuchanh.service_quanly_nguoidung.client") // thêm dòng này
public class ServiceQuanlyNguoidungApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceQuanlyNguoidungApplication.class, args);
	}

}
