package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.Address;
import com.IIA.Models.User;
import com.IIA.Repositories.AddressRepository;
import com.IIA.Repositories.UserRepository;

@Service
public class AddressService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private AddressRepository addressRepository;

	public Address addAddress(Long userId, Address address) {
		User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("user not found"));
		address.setUser(user);
		return addressRepository.save(address);
	}

	public Address getAddress(Long id) {
		return addressRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("address not found"));
	}

	public List<Address> getAddressesByUser(Long userId) {
		return addressRepository.findAllByUser_Id(userId);
	}

	public List<Address> getAllAdress() {
		return addressRepository.findAll();
	}

	public Address editAddress(Long id, Address address) {
		Address edit = addressRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("address not found"));

		if (address.getAddressCategory() != null) {
			edit.setAddressCategory(address.getAddressCategory());
		}
		if (address.getCity() != null) {
			edit.setCity(address.getCity());
		}
		if (address.getCountry() != null) {
			edit.setCountry(address.getCountry());
		}
		if (address.getDoorNumber() != null) {
			edit.setDoorNumber(address.getDoorNumber());
		}
		if (address.getLandMark() != null) {
			edit.setLandMark(address.getLandMark());
		}
		if (address.getState() != null) {
			edit.setState(address.getState());
		}
		if (address.getPinCode() != null) {
			edit.setPinCode(address.getPinCode());
		}

		return addressRepository.save(edit);
	}

	public void deleteAddress(Long id) {
		Address address = addressRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("address not found"));
		addressRepository.delete(address);
	}

}
