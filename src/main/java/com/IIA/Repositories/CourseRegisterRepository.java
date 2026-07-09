package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.IIA.Models.CourseRegister;

public interface CourseRegisterRepository extends JpaRepository<CourseRegister, Long>{

//	Optional<CourseRegister> findByUserIdAndCourseIdAndRegistrationStatus(Long userId, Long courseId,
//			CourseRegistrationStatus registered);

	List<CourseRegister> findAllByUserId(Long userId);

//	List<CourseRegister> findAllByVendorId(Long vendorId);

//	List<CourseRegister> findAllByCouseRegisterItem_VendorId(Long vendorId);

//	@Query("SELECT cr FROM CourseRegister cr JOIN cr.courseRegisterItems cri WHERE cri.vendorId = ?1")
//    List<CourseRegister> findByCourseRegisterItems_VendorId(Long vendorId);

//	List<CourseRegister> findByItems_VendorId(Long vendorId);

	 @Query("SELECT DISTINCT cr FROM CourseRegister cr " +
	           "JOIN cr.items item " +
	           "WHERE item.vendorId = :vendorId " +
	           "ORDER BY cr.registeredDate DESC")
	    List<CourseRegister> findByVendorId(@Param("vendorId") Long vendorId);

	List<CourseRegister> findByItems_CourseIdAndUserIdIn(Long courseId, List<Long> userIds);

}
