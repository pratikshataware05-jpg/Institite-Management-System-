package com.cjc.ims.app.repository;

import java.util.List;

import com.cjc.ims.app.model.Batch;
import com.cjc.ims.app.model.Course;
import com.cjc.ims.app.model.Faculty;
import com.cjc.ims.app.model.Student;



public interface InstituteRepository  {

	void saveCourse(Course c ) ;
	List<Course> getAllcourses();
	
	void saveFaculty(Faculty f );
	List<Faculty> getAllFacilties();
	
	void saveBatch(Batch b);
    List<Batch> getAllBatches();
    
    void saveStudent(Student s);
    List<Student> getAllStudents();
	
	
}
