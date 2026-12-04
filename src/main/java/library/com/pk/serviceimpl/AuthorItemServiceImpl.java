package library.com.pk.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import library.com.pk.dao.AuthorItemDao;
import library.com.pk.nav.AuthorItem;
import library.com.pk.service.AuthorItemService;

@Service
public class AuthorItemServiceImpl implements AuthorItemService{

	
	@Autowired
	AuthorItemDao authorItemDao;
	
	@Override
	public List<AuthorItem> allAuthorItemName() {
		List<AuthorItem>  allItem = authorItemDao.findAll();
		return allItem;
	}

}
