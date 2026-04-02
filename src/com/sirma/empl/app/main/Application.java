package com.sirma.empl.app.main;

import java.util.List;

import com.sirma.empl.proc.*;

/**
 * Application displaying the employees pair worked time based on employee working time on projects.
 * It requires CSV file name as command line parameter.
 * <p>
 * CSV file should contain employees working time by projects in the following format:
 * EmplID, ProjectID, DateFrom, DateTo
 *
 * @author Petya Docheva
 *
 */
public class Application {

	public static void main(String[] args) {
		if (args.length > 0) {
			String fnam = args[0];
			String fileExt = AbstractEmployeesProcessor.getFileExtension(fnam);

			if (fileExt != null && fileExt.equals("csv")) {
				EmployeesProcessor proc = new EmployeesCSVProcessor();
				List<EmployeesPairTime> pairLst = proc.process(fnam);
				System.out.println("Employee ID #1, Employee ID #2, Project ID, Days Worked");
				for (EmployeesPairTime ept: pairLst) {
					System.out.println(ept.getEmplId1() + ", " + ept.getEmplId2() + ", " + ept.getProjectId() + ", " + ept.getWorkDays());
				}
			}
			else {
				System.err.println("Unsupported file type.");
			}
		}
		else {
			System.err.println("Invalid command line parameters. CSV file name should be the first parameter.");
		}
	}
}
