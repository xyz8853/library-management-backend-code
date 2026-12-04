package library.com.pk.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import library.com.pk.nav.AuthorItem;

public interface AuthorItemDao extends JpaRepository<AuthorItem, Integer>{

}
