package com.sirma.empl.proc;

import java.text.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Abstract class that processes employees working time on projects.
 * <p>
 * It does not depend on specific file format. Its child classes are responsible for different file formats processing.
 * Their only task is to read the content of the file with a specific format and to provide a list of
 * <code>EmployeeProjectTime</code> objects to this abstract class. 
 *
 * @author Petya Docheva
 *
 */
public abstract class AbstractEmployeesProcessor implements EmployeesProcessor {

	/** Supported date formats. */
	public static final DateFormat[] DATE_FORMATS = {
		new SimpleDateFormat("yyyy-MM-dd"),
		new SimpleDateFormat("EEE MMM dd yyyy"),
		new SimpleDateFormat("EEE, MMM dd yyyy"),
		new SimpleDateFormat("EEE, yyyy.MM.dd"),
		new SimpleDateFormat("EEEE, MMMM d, yyyy"),
		new SimpleDateFormat("E, y-M-d"),
		new SimpleDateFormat("MM/dd/yyyy"),
		new SimpleDateFormat("dd/MM/yyyy"),
		new SimpleDateFormat("dd-MM-yyyy"),
		new SimpleDateFormat("dd.MM.yyyy")
	};

	public List<EmployeesPairTime> process(String fileName) {
		// get the data of the input file as a list of EmployeeProjectTime objects
		List<EmployeeProjectTime> emplList = importFileData(fileName);

		// the result list
		List<EmployeesPairTime> pairList = new ArrayList<>();
		Date today = new Date();

		// go through each object from the input file
		for (EmployeeProjectTime empl1: emplList) {
			// if Date To is Null meaning that the employee still works on the project, assume it is today
			// in order to calculate the worked days correctly as of today
			Date dateTo = empl1.getDateTo() != null ? empl1.getDateTo() : today;

			// find employees that were working on the same project at the same time
			List<EmployeeProjectTime> empl2List = emplList.stream()
					.filter(o -> o.getEmplId() > empl1.getEmplId() &&
								o.getProjectId() == empl1.getProjectId() &&
								o.getDateFrom().compareTo(dateTo) <= 0 && 
								(o.getDateTo() != null && o.getDateTo().compareTo(empl1.getDateFrom()) >=0 || o.getDateTo() == null))
					.collect(Collectors.toList());

			// go through each employee who have worked on the same project at the same time
			for (EmployeeProjectTime empl2: empl2List) {
				Date dateTo2 =  empl2.getDateTo() != null ? empl2.getDateTo() : today;
				long daysDiff = getMatchingDaysNum(empl1.getDateFrom(), dateTo, empl2.getDateFrom(), dateTo2);
				if (daysDiff > 0) {
					// it's possible two employees have worked on the same project at the same time a few times in the years
					EmployeesPairTime ept = pairList.stream().filter(o -> o.getEmplId1() == empl1.getEmplId() && 
													o.getEmplId2() == empl2.getEmplId() &&
													o.getProjectId() == empl1.getProjectId()).findFirst().orElse(null);
					if (ept != null) {
						// this employees pair doesn't work on the same project at the same time for first time,
						// sum the old worked days with the current ones 
						ept.setWorkDays(ept.getWorkDays() + daysDiff);
					}
					else {
						// this employees pair works on the same project at the same time for first time
						pairList.add(new EmployeesPairTime(empl1.getEmplId(), empl2.getEmplId(), empl1.getProjectId(), daysDiff));
					}
				}
			}
		}

		// sort the result list by worked days descending
		Collections.sort(pairList, (EmployeesPairTime o1, EmployeesPairTime o2) -> {
			if (o1.getWorkDays() != o2.getWorkDays()) {
				return o1.getWorkDays() > o2.getWorkDays() ? -1 : 1;
			}
			else if (o1.getEmplId1() != o2.getEmplId1()) {
				return o1.getEmplId1() < o2.getEmplId1() ? -1 : 1;
			}
			else if (o1.getEmplId2() != o2.getEmplId2()) {
				return o1.getEmplId2() < o2.getEmplId2() ? -1 : 1;
			}
			else if (o1.getProjectId() != o2.getProjectId()) {
				return o1.getProjectId() < o2.getProjectId() ? -1 : 1;
			}
			return 0;
		});
		
		return pairList;
	}

	abstract List<EmployeeProjectTime> importFileData(String fileName);

	private long getMatchingDaysNum(Date dateFrom1, Date dateTo1, Date dateFrom2, Date dateTo2) {
		Date dateFrom = dateFrom1.compareTo(dateFrom2) > 0 ? dateFrom1 : dateFrom2;
		Date dateTo = dateTo1.compareTo(dateTo2) < 0 ? dateTo1 : dateTo2;

		LocalDate ldatFrom = dateFrom.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		LocalDate ldatTo = dateTo.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		return ChronoUnit.DAYS.between(ldatFrom, ldatTo) + 1; // assume DateTo value means inclusive
	}

	public static String getFileExtension(String fnam) {
		int pos = fnam.lastIndexOf(".");
		return pos > 0 ? fnam.substring(pos + 1).toLowerCase() : "";
	}

	protected Date str2Date(String dt) {
		if (dt == null || dt.trim().length() == 0 || dt.equalsIgnoreCase("NULL")) {
			return null;
		}

		for (DateFormat df: DATE_FORMATS) {
			try {
				return df.parse(dt);
			}
			catch (ParseException e) {
				// date format is different and cannot be parsed
			}
		}
		// the date doesn't match any supported format
		return null;
	}
}
