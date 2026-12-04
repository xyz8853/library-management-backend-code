package library.com.pk.nav;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name="author_item")
public class AuthorItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int authorItemId;
	private String authorItemName;
	
	
	
	public int getAuthorItemId() {
		return authorItemId;
	}
	public void setAuthorItemId(int authorItemId) {
		this.authorItemId = authorItemId;
	}
	public String getAuthorItemName() {
		return authorItemName;
	}
	public void setAuthorItemName(String authorItemName) {
		this.authorItemName = authorItemName;
	}
	@Override
	public String toString() {
		return "AuthorItem [authorItemId=" + authorItemId + ", authorItemName=" + authorItemName + "]";
	}
	
	
}
