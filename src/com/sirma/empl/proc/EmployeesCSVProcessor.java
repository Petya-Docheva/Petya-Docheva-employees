package com.sirma.empl.proc;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 * Processor of CSV file containing employee working time on projects.
 * The data should be in the following format:
 * <dd>
 * 	<code>EmplID, ProjectID, DateFrom, DateTo</code><br>
 * 	<code>1001,10, 2019-01-01, 2022-09-30</code><br>
 * 	<code>1001,11, 2022-10-01, NULL</code><br>
 * 	<code>1002,8, 2019-08-01, 2021-01-31</code><br>
 * 	<code>1002,10, 2021-02-01, 2023-10-31</code>
 * </dd>
 * 
 * @author Petya Docheva
 *
 */
public class EmployeesCSVProcessor extends AbstractEmployeesProcessor {

	private static final String DATA_SEPARATOR = ",";

	public List<EmployeeProjectTime> importFileData(String fileName) {
		List<EmployeeProjectTime> emplLst = new ArrayList<>();
		try (Scanner sc = new Scanner(Paths.get(fileName))) {
			sc.useDelimiter(System.getProperty("line.separator"));
			while (sc.hasNext()) {
				String dataLine = sc.next();
				EmployeeProjectTime ept = getEmplProjectTime(dataLine);
				if (ept != null) {
					emplLst.add(ept);
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return emplLst;
	}

	private EmployeeProjectTime getEmplProjectTime(String dataLine) {
		long emplId = 0;
		long projectId = 0;
		Date dtFrom = null;
		Date dtTo = null;

		try (Scanner sc = new Scanner(dataLine)) {
			sc.useDelimiter(DATA_SEPARATOR);
			if (sc.hasNext()) {
				emplId = Long.parseLong(sc.next().trim());
			}
			if (sc.hasNext()) {
				projectId = Long.parseLong(sc.next().trim());
			}
			if (sc.hasNext()) {
				dtFrom = str2Date(sc.next().trim());
			}
			if (sc.hasNext()) {
				dtTo = str2Date(sc.next().trim());
			}
			// the data are assumed correct if Employee ID and Project ID are positive numbers and Date From is valid date,
			// all incorrect data will be silently ignored
			if (emplId > 0 && projectId > 0 && dtFrom != null) {
				return new EmployeeProjectTime(emplId, projectId, dtFrom, dtTo);
			}
		}
		catch (NumberFormatException e) {
			// the current line doesn't contain the expected data, it could be a header, skip it
		}
		return null;
	}

}
