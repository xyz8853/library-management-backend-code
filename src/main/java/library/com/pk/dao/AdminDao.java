package library.com.pk.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import library.com.pk.entity.Admin;

public interface AdminDao extends JpaRepository<Admin, Integer>{

	Admin findByAdminPassword(String adminPassword);
}
