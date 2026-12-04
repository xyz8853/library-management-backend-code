package library.com.pk.dao;



import java.util.List;
import org.springframework.stereotype.Repository;
import library.com.pk.entity.OurTeam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


@Repository
public interface OurTeamDao  extends JpaRepository<OurTeam, Integer>{

	@Query(value = "SELECT t FROM OurTeam t JOIN FETCH t.skills")
    public abstract List<OurTeam>  findAllOurTeamInfo();
	
	   @Query("SELECT t FROM OurTeam t JOIN FETCH t.skills WHERE t.teamId = :id")
	    OurTeam findTeamWithSkills(@Param("id") int id);

    
}
