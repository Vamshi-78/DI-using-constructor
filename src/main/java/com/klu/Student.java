package com.klu;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student 
{
	//Non Primitive
	Course c1;
	//Primitive Data
	int sid;
	String sname;
	String gender;
	double scgpa;
	//wrapper Classes
	Integer sage;
	Float smarks;
	//Arrays Data
	String[] sisubjects;
	//collection Frameworks
	List<String> cfriends;
	Set<String> fheronames;
	Map<String,Integer> semMarks;
	
	public Student(Course c1, int sid, String sname, String gender, double scgpa, Integer sage, Float smarks,
			String[] sisubjects, List<String> cfriends, Set<String> fheronames, Map<String, Integer> semMarks) {
		super();
		this.c1 = c1;
		this.sid = sid;
		this.sname = sname;
		this.gender = gender;
		this.scgpa = scgpa;
		this.sage = sage;
		this.smarks = smarks;
		this.sisubjects = sisubjects;
		this.cfriends = cfriends;
		this.fheronames = fheronames;
		this.semMarks = semMarks;
	}
	public void display() {
		System.out.println("Student Details are");
		System.out.println("Student ID is:"+sid);
		System.out.println("Student Name is:"+sname);
		System.out.println("Gender is:"+gender);
		System.out.println("Student CGPA is:"+scgpa);
		System.out.println("Age:"+sage);
		System.out.println("Student Marks:"+smarks);
		System.out.println("Student intrested subjects are:"+sisubjects);
		for(String s1:sisubjects) {
			System.out.println(s1);
		}
		System.out.println("Student close Friends are:"+cfriends);
		System.out.println("Student Favourite Hero Names are:"+fheronames);
		System.out.println("Student Sem wise marks are:"+semMarks);
		System.out.println("Course name: "+c1.getCourseName()+"Duration for course completion: "+c1.getDuration()+" months");
		
	}
	
}
