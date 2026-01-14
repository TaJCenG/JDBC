package com.jdbc.factory;

import com.jdbc.service.IStudentService;
import com.jdbc.service.StudentServiceImpl;

public class StudentServiceFactory {

	private static IStudentService studentServiceImpl;

	private StudentServiceFactory() {
		// TODO Auto-generated constructor stub
	}

	public static IStudentService getStudentService() {
		if (studentServiceImpl == null)
			studentServiceImpl = new StudentServiceImpl();

		return studentServiceImpl;
	}
}
