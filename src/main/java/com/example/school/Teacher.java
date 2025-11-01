package com.example.school;

import java.util.Map;

public class Teacher {
	private String teacherName;
	private String[] classesHandled;
	private Map<String, Integer> subjectExperience;
	
	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}
	public void setClassesHandled(String[] classesHandled) {
		this.classesHandled = classesHandled;
	}
	public void setSubjectExperience(Map<String, Integer> subjectExperience) {
		this.subjectExperience = subjectExperience;
	}
	
	public void displayTeacherInfo() {
		System.out.println("Teacher : " +teacherName);
		System.out.println("Classes handeled :");
		for(String c : classesHandled) System.out.println(c + " ");
		System.out.println("\nExperience per subject");
		subjectExperience.forEach((sub,exp)->System.out.println(sub + "->" + exp + "years"));
	}

}
