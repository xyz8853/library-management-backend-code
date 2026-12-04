package library.com.pk.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class OurTeam{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int teamId;
	
	private String teamMemberName;
	
	//by using this concept we can retrieve parent with child all data (skill)
	/*
	 * import : cascade = CascadeType.ALL use to same operation parent executed then child also same query executed
	 * mostly use of , delete, update, insert etc
	 * */
	
//	 @OneToMany(mappedBy = "ourTeam",  fetch = FetchType.EAGER)
//	  private List<Skill> skills;

	 // by using this concept we can retrieve only parent data not child data(skill)
	 /*
	  *  Important : if we are use the 'fetch = FetchType.LAZY' then automatically skill data not fetch without write custom query in dao repository
	  * */
	 
	 @OneToMany(mappedBy = "ourTeam",
	           fetch = FetchType.LAZY)
	 @JsonManagedReference
	private List<Skill> skills;
	 
	public int getTeamId() {
		return teamId;
	}

	public void setTeamId(int teamId) {
		this.teamId = teamId;
	}

	public String getTeamMemberName() {
		return teamMemberName;
	}

	public void setTeamMemberName(String teamMemberName) {
		this.teamMemberName = teamMemberName;
	}

	public List<Skill> getSkills() {
		return skills;
	}

	public void setSkills(List<Skill> skills) {
		this.skills = skills;
	}

	@Override
	public String toString() {
		return "OurTeam [teamId=" + teamId + ", teamMemberName=" + teamMemberName + ", skills=" + skills + "]";
	}
	 
	 
//	private String qualification;
//	private String workingPlace;
//	private int experience;
//	
//	
//	
	 
	 
}
