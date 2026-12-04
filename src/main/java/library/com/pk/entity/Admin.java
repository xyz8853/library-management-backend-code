package library.com.pk.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name="admin_details")
public class Admin {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int adminId;
	private String adminName;
	private String adminEmail;
	private String adminPhoneNo;
	private String adminAddress;
	private String adminAdharNo;
	private int adminAge;
	private String adminPassword;
	
	public int getAdminId() {
		return adminId;
	}
	public void setAdminId(int adminId) {
		this.adminId = adminId;
	}
	public String getAdminName() {
		return adminName;
	}
	public void setAdminName(String adminName) {
		this.adminName = adminName;
	}
	public String getAdminEmail() {
		return adminEmail;
	}
	public void setAdminEmail(String adminEmail) {
		this.adminEmail = adminEmail;
	}
	public String getAdminPhoneNo() {
		return adminPhoneNo;
	}
	public void setAdminPhoneNo(String adminPhoneNo) {
		this.adminPhoneNo = adminPhoneNo;
	}
	public String getAdminAddress() {
		return adminAddress;
	}
	public void setAdminAddress(String adminAddress) {
		this.adminAddress = adminAddress;
	}
	public String getAdminAdharNo() {
		return adminAdharNo;
	}
	public void setAdminAdharNo(String adminAdharNo) {
		this.adminAdharNo = adminAdharNo;
	}
	public int getAdminAge() {
		return adminAge;
	}
	public void setAdminAge(int adminAge) {
		this.adminAge = adminAge;
	}
	public String getAdminPassword() {
		return adminPassword;
	}
	public void setAdminPassword(String adminPassword) {
		this.adminPassword = adminPassword;
	}
	@Override
	public String toString() {
		return "Admin [adminId=" + adminId + ", adminName=" + adminName + ", adminEmail=" + adminEmail
				+ ", adminPhoneNo=" + adminPhoneNo + ", adminAddress=" + adminAddress + ", adminAdharNo=" + adminAdharNo
				+ ", adminAge=" + adminAge + ", adminPassword=" + adminPassword + "]";
	}
	
	
}
