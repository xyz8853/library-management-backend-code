package library.com.pk.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Skill {

	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long skillId;

	    private String skillName;

	    @ManyToOne
	    @JoinColumn(name = "team_id")
	    @JsonBackReference
	    private OurTeam ourTeam;

		public Long getSkillId() {
			return skillId;
		}

		public void setSkillId(Long skillId) {
			this.skillId = skillId;
		}

		public String getSkillName() {
			return skillName;
		}

		public void setSkillName(String skillName) {
			this.skillName = skillName;
		}

		public OurTeam getOurTeam() {
			return ourTeam;
		}

		public void setOurTeam(OurTeam ourTeam) {
			this.ourTeam = ourTeam;
		}

		@Override
		public String toString() {
			return "Skill [skillId=" + skillId + ", skillName=" + skillName + ", ourTeam=" + ourTeam + "]";
		}
	    
	    
	    
}
