package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.Speaker;
import com.IIA.Repositories.SpeakerRepository;

@Service
public class SpeakerService {
	
	@Autowired
	private SpeakerRepository speakerRepository;

	public Speaker addSpeaker(Speaker speaker) {
		return speakerRepository.save(speaker);
	}

	public Speaker getSpeaker(Long id) {
		return speakerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("speaker not found"));
	}

	public List<Speaker> getAllSpeakers() {
		return speakerRepository.findAll();
	}

	public Speaker editSpeaker(Long id, Speaker speaker) {
		Speaker edit = speakerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("speaker not found"));
		if(speaker.getAreas()!=null) {
			edit.setAreas(speaker.getAreas());
		}
		if(speaker.getBio()!=null) {
			edit.setBio(speaker.getBio());
		}
		if(speaker.getComments()!=null) {
			edit.setComments(speaker.getComments());
		}
		if(speaker.getCompany()!=null) {
			edit.setCompany(speaker.getCompany());
		}
		if(speaker.getDescription()!=null) {
			edit.setDescription(speaker.getDescription());
		}
		if(speaker.getEmail()!=null) {
			edit.setEmail(speaker.getEmail());
		}
		if(speaker.getFormat()!=null) {
			edit.setFormat(speaker.getFormat());
		}
		if(speaker.getLinkedIn()!=null) {
			edit.setLinkedIn(speaker.getLinkedIn());
		}
		if(speaker.getName()!=null) {
			edit.setName(speaker.getName());
		}
		if(speaker.getPhoneNumber()!=null) {
			edit.setPhoneNumber(speaker.getPhoneNumber());
		}
		if(speaker.getProfessionalTittle()!=null) {
			edit.setProfessionalTittle(speaker.getProfessionalTittle());
		}
		if(speaker.getResume()!=null) {
			edit.setResume(speaker.getResume());
		}
		if(speaker.getSpeakerExperience()!=null) {
			edit.setSpeakerExperience(speaker.getSpeakerExperience());
		}
		return speakerRepository.save(edit);
	}

	public void deleteSpeaker(Long id) {
		Speaker speaker = speakerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("speaker not found"));
		if(speaker == null) {
			throw new ResourceNotFoundException("speaker not found");
		}
		speakerRepository.delete(speaker);
		
	}

}
