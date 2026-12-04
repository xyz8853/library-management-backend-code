package library.com.pk.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import library.com.pk.dao.ReturnBookInfoDao;
import library.com.pk.entity.ReturnBookInfo;
import library.com.pk.service.ReturnBookInfoService;

@Service
public class ReturnBookInfoServiceImpl implements ReturnBookInfoService{

	@Autowired
	ReturnBookInfoDao dao;
	
	@Override
	public String addReturnBookInfo(ReturnBookInfo returnBookInfo) {
		ReturnBookInfo info=null;
		try {
				info = dao.save(returnBookInfo);
		}catch(NullPointerException e){
			System.out.println(e);
		}
		if(info!=null)
			  return "Return Book Info Successfully Update....";
		else
			return "Data Not Insert In Database...??";
	}

	@Override
	public List<ReturnBookInfo> getAllReturnBookInfo() {
		List<ReturnBookInfo> listReturnBook = dao.findAll();
		return listReturnBook;
	}

	@Override
	public List<ReturnBookInfo> getByUserId(Long userId) {
		List<ReturnBookInfo> list = dao.findByUserId(userId);
		return list;
	}
	
}
