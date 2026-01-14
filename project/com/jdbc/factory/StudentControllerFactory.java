package com.jdbc.factory;

import com.jdbc.controller.IStudentController;
import com.jdbc.controller.StudentControllerImpl;

public class StudentControllerFactory {

	private static IStudentController studentController = null;

	private StudentControllerFactory() {

	}
	public static IStudentController getStudentController() {

		if (studentController == null)
			studentController = new StudentControllerImpl();

		return studentController;

	}

}
