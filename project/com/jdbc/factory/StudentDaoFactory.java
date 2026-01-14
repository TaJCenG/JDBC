package com.jdbc.factory;

import com.jdbc.dao.IStudentDao;
import com.jdbc.dao.StudentDaoImpl;

public class StudentDaoFactory {

	private static IStudentDao studentDao = null;

	private StudentDaoFactory() {
	}

	public static  IStudentDao getStudentDao() {
		if (studentDao == null)
			studentDao = new StudentDaoImpl();

		return studentDao;
	}
}
