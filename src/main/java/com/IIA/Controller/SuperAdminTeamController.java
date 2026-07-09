package com.IIA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.SuperAdminTeam;
import com.IIA.Service.SuperAdminTeamService;

@RestController
@RequestMapping("/admin-team")
public class SuperAdminTeamController {

	@Autowired
	private SuperAdminTeamService teamService;
	
	@PostMapping("/add/{adminId}")
	public ResponseEntity<?> addTeam(@PathVariable Long adminId, @RequestBody SuperAdminTeam team) {
		SuperAdminTeam adminTeam = teamService.addTeam(adminId,team);
		return new ResponseEntity<>(adminTeam,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getTeamById(@PathVariable Long id) {
		SuperAdminTeam team = teamService.getTeamById(id);
		return ResponseEntity.ok(team);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllTeam(){
		List<SuperAdminTeam> adminTeams = teamService.getAllTeam();
		return ResponseEntity.ok(adminTeams);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editTeam(@PathVariable Long id, @RequestBody SuperAdminTeam team) {
		SuperAdminTeam adminTeam = teamService.editTeam(id,team);
		return new ResponseEntity<>(adminTeam,HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteTeam(@PathVariable Long id) {
		teamService.deleteTeam(id);
		return ResponseEntity.ok("memeber deleted");
	}

}
