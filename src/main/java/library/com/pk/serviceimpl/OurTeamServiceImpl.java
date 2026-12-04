package library.com.pk.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import library.com.pk.dao.OurTeamDao;
import library.com.pk.entity.OurTeam;
import library.com.pk.service.OurTeamService;

@Service
public class OurTeamServiceImpl implements OurTeamService{
	

    @Autowired
    private OurTeamDao teamDao;

    public OurTeam getTeamMemberById(int teamid) {
        return  teamDao.findById(teamid).orElse(null);
    }

	@Override
	public List<OurTeam> getAllTeam() {
		return teamDao.findAll();
	}

	@Override
	public OurTeam findByOurTeamDataById(int teamId) {
		OurTeam opt = teamDao.findTeamWithSkills(teamId);
		return opt;
	}
}
