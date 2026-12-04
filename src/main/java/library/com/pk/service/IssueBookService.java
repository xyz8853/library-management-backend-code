package library.com.pk.service;

import java.util.List;

import library.com.pk.entity.IssueBook;

public interface IssueBookService {

	public String addIssueBookInfoDetails(IssueBook issueBook);
	public List<IssueBook> allIssueBookInfo();
	public IssueBook getByIdIssueBookInfo(int issueIdNo);
	public String updateIssueBookInfo(IssueBook issueBook);
	public String deleteIssueBookById(int issueIdNo);
	public List<IssueBook> getByIssueUserIdAndBookStatus(int issue_user_id, String issue_status);
	public List<IssueBook> getByIdNameIssuedBookReturnStatus(int issueUserId, String issueStatus);
}
