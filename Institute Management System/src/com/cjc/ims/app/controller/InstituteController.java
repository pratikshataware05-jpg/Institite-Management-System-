package com.cjc.ims.app.controller;
import com.cjc.ims.app.serviceimpl.Karvenagar;

public class InstituteController {
	 Karvenagar k = new Karvenagar();
	
	public void addcourse() {
		k.addCourse();
	}
	public void viewcourse() {
	k.viewCourse();
	}
	public void addFaculty() {
		k.addFaculty();
		}
	
    public void viewFaculty() {
    	k.viewFaculty();
    	}
    public void addBatch() {
    	k.addBatch();
    	}
    public void viewBatch() { 
    	k.viewBatch();
    }
    public void addStudent() {
    	k.addStudent(); 
    	}
    public void viewStudent() {
    	k.viewStudent();
}
}