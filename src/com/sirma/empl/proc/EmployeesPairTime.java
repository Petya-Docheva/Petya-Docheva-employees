package com.sirma.empl.proc;

/**
 * The employees pair time spent on a specific project.
 *
 * @author Petya Docheva
 *
 */
public class EmployeesPairTime {

	/** The identifier of the first employee in the pair. */
	long emplId1;

	/** The identifier of the second employee in the pair. */
	long emplId2;

	/** The identifier of the project the employees pair has worked on at the same time. */
	long projectId;

	/** The number of days the employees pair has worked together on the project. */
	long workDays;

	public EmployeesPairTime(long emplId1, long emplId2, long projectId, long workDays) {
		this.emplId1 = emplId1;
		this.emplId2 = emplId2;
		this.projectId = projectId;
		this.workDays = workDays;
	}

	public long getEmplId1() {
		return emplId1;
	}

	public void setEmplId1(long emplId1) {
		this.emplId1 = emplId1;
	}

	public long getEmplId2() {
		return emplId2;
	}

	public void setEmplId2(long emplId2) {
		this.emplId2 = emplId2;
	}

	public long getProjectId() {
		return projectId;
	}

	public void setProjectId(long projectId) {
		this.projectId = projectId;
	}

	public long getWorkDays() {
		return workDays;
	}

	public void setWorkDays(long workDays) {
		this.workDays = workDays;
	}

}
