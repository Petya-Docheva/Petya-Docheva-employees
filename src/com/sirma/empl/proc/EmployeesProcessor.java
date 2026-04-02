package com.sirma.empl.proc;

import java.util.List;

/**
 * Processor of employees working time on projects.
 *
 * @author Petya Docheva
 *
 */
public interface EmployeesProcessor {

	/**
	 * Processes input file containing data about employees working time on projects
	 * and returns a list with employees pair that have worked on the same project at the same time.
	 *  
	 * @param fileName the input file name
	 * @return a list with employees pair that have worked on the same project at the same time sorted by worked days
	 */
	List<EmployeesPairTime> process(String fileName);
}
