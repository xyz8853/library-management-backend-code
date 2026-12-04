package library.com.pk.navController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import library.com.pk.nav.AuthorItem;
import library.com.pk.service.AuthorItemService;



@CrossOrigin("*")
@RestController
public class AuthorItemController {

	
	@Autowired
	AuthorItemService itemService;
	
	@GetMapping("/all-author-item-name")
	public List<AuthorItem> getAllAuthorItemName(){
		return itemService.allAuthorItemName();
	}
}
