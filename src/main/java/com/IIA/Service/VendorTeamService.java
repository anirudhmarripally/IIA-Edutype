package com.IIA.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.Vendor;
import com.IIA.Models.VendorTeam;
import com.IIA.Repositories.VendorRepository;
import com.IIA.Repositories.VendorTeamRepository;

@Service
public class VendorTeamService {
	
	@Autowired
	private VendorTeamRepository adminRepo;
	
	@Autowired
	private VendorRepository vendorRepo;
	
	public List<VendorTeam> getAllByVendorId(Long vendorId) {
		List<VendorTeam> list = this.adminRepo.findByVendorId(vendorId);
		return list;
	}

	public VendorTeam editAdmin(VendorTeam adminTeamDto, Long teamId) {
		VendorTeam entity = this.adminRepo.findById(teamId)
				.orElseThrow(() -> new ResourceNotFoundException("id not found"));
		if (adminTeamDto.getDescription() != null) {
			entity.setDescription(adminTeamDto.getDescription());
		}
		if (adminTeamDto.getDesignation() != null) {
			entity.setDesignation(adminTeamDto.getDesignation());
		}
		if (adminTeamDto.getImage() != null) {
			entity.setImage(adminTeamDto.getImage());
		}
		if (adminTeamDto.getName() != null) {
			entity.setName(adminTeamDto.getName());
		}
		VendorTeam updatedEntity = this.adminRepo.save(entity);
		VendorTeam dto = new VendorTeam();

		dto.setDescription(updatedEntity.getDescription());
		dto.setDesignation(updatedEntity.getDesignation());
		dto.setImage(updatedEntity.getImage());
		dto.setName(updatedEntity.getName());
		dto.setVendorId(updatedEntity.getVendorId());

		return dto;
	}

	
	public Optional<VendorTeam> getById(Long teamId) {
		Optional<VendorTeam> optional = this.adminRepo.findById(teamId);
		return optional;
	}

	
	public void deleteById(Long teamId) {
		Optional<VendorTeam> opt = this.adminRepo.findById(teamId);
		if (opt.isPresent()) {
			this.adminRepo.deleteById(teamId);

		} else {
			throw new ResourceNotFoundException("user Not Found");
		}

	}


	public VendorTeam teamAdd(Long vendorId, VendorTeam teamEntity) {
		Vendor vendor = vendorRepo.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendor not found with id: "+vendorId));
		teamEntity.setVendorId(vendorId);
		return adminRepo.save(teamEntity);
	}

}
