package library.com.pk.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import library.com.pk.dao.CategoryItemDao;
import library.com.pk.nav.CategoryItem;
import library.com.pk.service.CategoryItemService;


@Service
public class CategoryItemServiceImpl implements CategoryItemService {

	@Autowired
	CategoryItemDao categoryItemDao;
	
	@Override
	public List<CategoryItem> allCategoryItemName() {
		List<CategoryItem> allItem = categoryItemDao.findAll();
		return allItem;
	}

}
