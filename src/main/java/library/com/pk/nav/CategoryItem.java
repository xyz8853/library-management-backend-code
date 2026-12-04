package library.com.pk.nav;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



@Entity(name="category_item")
public class CategoryItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int categoryItemId;
	private String categoryItemName;
	
	
	public int getCategoryItemId() {
		return categoryItemId;
	}
	public void setCategoryItemId(int categoryItemId) {
		this.categoryItemId = categoryItemId;
	}
	public String getCategoryItemName() {
		return categoryItemName;
	}
	public void setCategoryItemName(String categoryItemName) {
		this.categoryItemName = categoryItemName;
	}
	@Override
	public String toString() {
		return "CategoryItem [categoryItemId=" + categoryItemId + ", categoryItemName=" + categoryItemName + "]";
	}
	
	
	
}
