package library.com.pk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import library.com.pk.entity.OurTeam;
import library.com.pk.service.OurTeamService;

@CrossOrigin("*")
@RestController
public class OurTeamController {

	@Autowired
	OurTeamService teamService;
	
//	@GetMapping("/get-team-info-by-id/{teamId}")
//	public OurTeam getTeamInfoById(@PathVariable int teamId) {
//		return teamService.getTeamMemberById(teamId);
//	}
	
	@GetMapping("/get-team-info-by-id/{teamId}")
    public OurTeam getAllTeamInfoById(@PathVariable int teamId) {
        return teamService.findByOurTeamDataById(teamId);

    }
	@GetMapping("/get-all-team")
	public List<OurTeam> getAllTeam() {
	    return teamService.getAllTeam();
	}
	
	@GetMapping("/length2/{name}")
	public int name(@PathVariable String name) {
		return name.length();
	}
}
