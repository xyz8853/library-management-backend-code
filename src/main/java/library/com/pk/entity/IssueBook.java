package library.com.pk.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity(name="issue_book_details")
public class IssueBook {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int issueIdNo;
	private int issueBookId;
	private int issueUserId;
	private String issueBookName;
	private String issueUserName;
	private String issueBookDate;
	private String issueBookReturnDate;
	private String issueStatus;
	
	
	public int getIssueIdNo() {
		return issueIdNo;
	}
	public void setIssueIdNo(int issueIdNo) {
		this.issueIdNo = issueIdNo;
	}
	public int getIssueBookId() {
		return issueBookId;
	}
	public void setIssueBookId(int issueBookId) {
		this.issueBookId = issueBookId;
	}
	public int getIssueUserId() {
		return issueUserId;
	}
	public void setIssueUserId(int issueUserId) {
		this.issueUserId = issueUserId;
	}
	public String getIssueBookName() {
		return issueBookName;
	}
	public void setIssueBookName(String issueBookName) {
		this.issueBookName = issueBookName;
	}
	public String getIssueUserName() {
		return issueUserName;
	}
	public void setIssueUserName(String issueUserName) {
		this.issueUserName = issueUserName;
	}
	public String getIssueBookDate() {
		return issueBookDate;
	}
	public void setIssueBookDate(String issueBookDate) {
		this.issueBookDate = issueBookDate;
	}
	public String getIssueBookReturnDate() {
		return issueBookReturnDate;
	}
	public void setIssueBookReturnDate(String issueBookReturnDate) {
		this.issueBookReturnDate = issueBookReturnDate;
	}
	public String getIssueStatus() {
		return issueStatus;
	}
	public void setIssueStatus(String issueStatus) {
		this.issueStatus = issueStatus;
	}
	@Override
	public String toString() {
		return "IssueBook [issueIdNo=" + issueIdNo + ", issueBookId=" + issueBookId + ", issueUserId=" + issueUserId
				+ ", issueBookName=" + issueBookName + ", issueUserName=" + issueUserName + ", issueBookDate="
				+ issueBookDate + ", issueBookReturnDate=" + issueBookReturnDate + ", issueStatus=" + issueStatus + "]";
	}
	
	
	
	
	
}
