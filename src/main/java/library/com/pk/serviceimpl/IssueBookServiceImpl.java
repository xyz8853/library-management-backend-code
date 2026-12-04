package library.com.pk.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import library.com.pk.dao.IssueBookDao;
import library.com.pk.entity.IssueBook;
import library.com.pk.service.BookService;
import library.com.pk.service.IssueBookService;


@Service
public class IssueBookServiceImpl implements IssueBookService{

	@Autowired
	BookService bookService;
	@Autowired
	IssueBookDao issueDao;
	
	@Override
	public String addIssueBookInfoDetails(IssueBook issueBook) {
		issueBook.setIssueBookName(issueBook.getIssueBookName().toUpperCase());
		issueBook.setIssueUserName(issueBook.getIssueUserName().toUpperCase());
		IssueBook issueBook2 = issueDao.save(issueBook);
		if(issueBook2 != null)
			 return "Issue Book Successfully Stored";
		return "Not Stored";
	}

	@Override
	public List<IssueBook> allIssueBookInfo() {
		List<IssueBook>  allList = issueDao.findAll();
		return allList;
	}

	@Override
	public IssueBook getByIdIssueBookInfo(int issueIdNo) {
		try {
			Optional<IssueBook> opt = issueDao.findById(issueIdNo);
			if(!(opt.isEmpty())) {
				return opt.get();
			}
		}catch(NullPointerException e) {
			System.err.println(e);
		}
		return null;
	}

	@Override
	public String updateIssueBookInfo(IssueBook issueBook) {
		try {
			Optional<IssueBook> opt = issueDao.findById(issueBook.getIssueBookId());
			if(!(opt.isEmpty())) {
					issueDao.save(issueBook);
				//update book status 
				bookService.updateBookStatusById(issueBook.getIssueBookId(), "AVAILABLE");
				return "IssueBook Successfully Update";
			}
		}catch(NullPointerException e) {
			System.out.println(e);
		}
		return null;
	}

	@Override
	public String deleteIssueBookById(int issueIdNo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<IssueBook> getByIssueUserIdAndBookStatus(int issueUserId, String issueStatus) {
		try {
				List<IssueBook> allInfo = issueDao.findByIssueUserIdAndIssueStatus(issueUserId, issueStatus);
				System.out.println("issue..book..service..executed...");
				return allInfo;
		}catch(NullPointerException e) {
			System.err.println(e);
		}
		return null;
	}

	@Override
	public List<IssueBook> getByIdNameIssuedBookReturnStatus(int issueUserId, String issueStatus) {
		try {
			    List<IssueBook> allInfo = issueDao.findByIssueUserIdAndIssueStatus(issueUserId, issueStatus);
			    return allInfo;
		}catch(NullPointerException e) {
			System.err.println(e);
		}
		return null;
	}

}
