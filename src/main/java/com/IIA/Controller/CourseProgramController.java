package com.IIA.Controller;

import java.util.List;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.IIA.Models.CourseProgram;

import com.IIA.Service.CourseProgramService;
@CrossOrigin
@RestController
@RequestMapping("/course")
public class CourseProgramController {

	@Autowired
    private CourseProgramService courseProgramService;

    @PostMapping("/add/{vendorId}/category/{categoryId}")
    public ResponseEntity<CourseProgram> create(@PathVariable Long vendorId,@PathVariable Long categoryId,@RequestBody CourseProgram courseProgram) {
        CourseProgram created = courseProgramService.createCourseProgram(vendorId,categoryId,courseProgram);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<CourseProgram> getById(@PathVariable Long id) {
        CourseProgram cp = courseProgramService.getCourseProgramById(id);
        return ResponseEntity.ok(cp);
    }
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<?> getByCategory(@PathVariable Long categoryId) {
    	List<CourseProgram> program = courseProgramService.getByCategory(categoryId);
    	return ResponseEntity.ok(program);
    }

    @GetMapping("/all")
    public ResponseEntity<List<CourseProgram>> getAll() {
        List<CourseProgram> all = courseProgramService.getAllCoursePrograms();  // <-- here
        return ResponseEntity.ok(all);
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<CourseProgram> update(@PathVariable Long id, @RequestBody CourseProgram courseProgram) {
        CourseProgram updated = courseProgramService.updateCourseProgram(id, courseProgram);
        return ResponseEntity.ok(updated);
    }
    @GetMapping("/vendor/{vendorId}")
    public ResponseEntity<?> getByVendorId(@PathVariable Long vendorId){
    	List<CourseProgram> courseProgram = courseProgramService.getByVendorId(vendorId);
    	return ResponseEntity.ok(courseProgram);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        courseProgramService.deleteCourseProgram(id);
        return ResponseEntity.ok("course deleted");
    }
    @PostMapping(path = "/{id}/upload-brochure",
    		 consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadBrochure(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        courseProgramService.uploadBrochureFile(id, file);
        return ResponseEntity.ok("Brochure uploaded successfully.");
    }

//    @GetMapping("/{id}/download-brochure")
//    public ResponseEntity<byte[]> downloadBrochure(@PathVariable Long id) {
//        CourseProgram cp = courseProgramService.getCourseProgramById(id);
//
//        if (cp.getBrochureFile() == null) {
//            return ResponseEntity.notFound().build();
//        }
//
//        return ResponseEntity.ok()
//                .header("Content-Disposition", "attachment; filename=\"" + cp.getBrochureFileName() + "\"")
//                .contentType(MediaType.parseMediaType(cp.getBrochureFileType()))
//                .body(cp.getBrochureFile());
//    }
    
}
