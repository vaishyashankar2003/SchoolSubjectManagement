package com.example.school;

public class Subject {
	 private String subjectCode;
	 private String subjectName;
	 
	 public Subject(String subjectCode, String subjectName) {
		this.subjectCode = subjectCode;
		this.subjectName = subjectName;
	 }
	 public String getsubjectName() {
		return subjectName;
		 
	 }
	 

}

/**

Question 3 — School Subject Management

Demonstrate hybrid configuration using XML + Annotations with Array and Map property injection.

Classes

1️.Subject
Fields: String subjectCode, String subjectName
Injection: Constructor-based

2️.Teacher
Fields: String teacherName, String[] classesHandled, Map<String, Integer> subjectExperience
Injection: Setter-based (@Autowired)

Method: displayTeacherInfo()

3️.Configuration
applicationContext.xml →
Define beans for Subject and Teacher
Enable component scan and annotation support

4. output=

Teacher : Mr. Sharma
Classes handeled :
10A 
10B 

Experience per subject
Mathematics->8years
Science->5years

**/