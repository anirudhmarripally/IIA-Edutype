package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.AdminUser;
import com.IIA.Models.SuperAdminTeam;
import com.IIA.Repositories.AdminUserRepository;
import com.IIA.Repositories.SuperAdminTeamRepository;

@Service
public class SuperAdminTeamService {
	
	@Autowired
	private SuperAdminTeamRepository teamRepository;
	
	@Autowired
	private AdminUserRepository adminUserRepository;

	public SuperAdminTeam addTeam(Long adminId, SuperAdminTeam team) {
		AdminUser adminUser = adminUserRepository.findById(adminId).orElseThrow(() -> new ResourceNotFoundException("admin not found"));
		team.setAdminUser(adminUser);
		return teamRepository.save(team);
	}

	public SuperAdminTeam getTeamById(Long id) {
		return teamRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found"));
	}

	public List<SuperAdminTeam> getAllTeam() {
		return teamRepository.findAll();
	}

	public SuperAdminTeam editTeam(Long id, SuperAdminTeam team) {
		SuperAdminTeam adminTeam = teamRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found"));
		
		if(team.getDescription()!=null) {
			adminTeam.setDescription(team.getDescription());
		}
		if(team.getDesignation()!=null) {
			adminTeam.setDesignation(team.getDesignation());
		}
		if(team.getImage()!=null) {
			adminTeam.setImage(team.getImage());
		}
		if(team.getName()!=null) {
			adminTeam.setName(team.getName());
		}
		return teamRepository.save(adminTeam);
	}

	public void deleteTeam(Long id) {
		SuperAdminTeam adminTeam = teamRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found"));
		teamRepository.delete(adminTeam);
		
	}

}
