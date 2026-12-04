package library.com.pk.navController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import library.com.pk.nav.CategoryItem;
import library.com.pk.service.CategoryItemService;

@CrossOrigin("*")
@RestController
public class CategoryItemController {

	@Autowired
	CategoryItemService itemService;
	
	@GetMapping("/all-category-item-name")
	public List<CategoryItem> getAllCategoryItemName(){
		return itemService.allCategoryItemName();
	}
}
