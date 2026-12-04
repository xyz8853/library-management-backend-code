package library.com.pk.service;

import java.util.List;

import library.com.pk.entity.OurTeam;

public interface OurTeamService {
	public List<OurTeam> getAllTeam();
	public OurTeam getTeamMemberById(int teamId);
	public OurTeam findByOurTeamDataById(int teamId);
}
