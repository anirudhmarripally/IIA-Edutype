package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.Trainer;
import com.IIA.Repositories.TrainerRepository;

@Service
public class TrainerService {

	@Autowired
	private TrainerRepository trainerRepository;

	public Trainer addTrainer(Trainer trainer) {
		return trainerRepository.save(trainer);
	}

	public Trainer getTrainer(Long id) {
		return trainerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("trainer not found"));
	}

	public List<Trainer> getAllTrainers() {
		return trainerRepository.findAll();
	}

	public Trainer editTrainer(Long id, Trainer trainer) {
		Trainer edit = trainerRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("trainer not found"));
		if (trainer.getAreas() != null) {
			edit.setAreas(trainer.getAreas());
		}
		if (trainer.getBio() != null) {
			edit.setBio(trainer.getBio());
		}
		if (trainer.getComments() != null) {
			edit.setComments(trainer.getComments());
		}
		if (trainer.getCompany() != null) {
			edit.setCompany(trainer.getCompany());
		}
		if (trainer.getDescription() != null) {
			edit.setDescription(trainer.getDescription());
		}
		if (trainer.getEmail() != null) {
			edit.setEmail(trainer.getEmail());
		}
		if (trainer.getFormat() != null) {
			edit.setFormat(trainer.getFormat());
		}
		if (trainer.getLinkedIn() != null) {
			edit.setLinkedIn(trainer.getLinkedIn());
		}
		if (trainer.getName() != null) {
			edit.setName(trainer.getName());
		}
		if (trainer.getPhoneNumber() != null) {
			edit.setPhoneNumber(trainer.getPhoneNumber());
		}
		if (trainer.getProfessionalTittle() != null) {
			edit.setProfessionalTittle(trainer.getProfessionalTittle());
		}
		if (trainer.getResume() != null) {
			edit.setResume(trainer.getResume());
		}
		if (trainer.getSpeakerExperience() != null) {
			edit.setSpeakerExperience(trainer.getSpeakerExperience());
		}
		return trainerRepository.save(edit);
	}

	public void deleteTrainer(Long id) {
		Trainer trainer = trainerRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("trainer not found"));

		trainerRepository.delete(trainer);

	}

}
