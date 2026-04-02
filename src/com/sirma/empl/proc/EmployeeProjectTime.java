package com.sirma.empl.proc;

import java.util.Date;

/**
 * The employee time spent on a specific project.
 *
 * @author Petya Docheva
 *
 */
public class EmployeeProjectTime {

	/** The employee identifier. */
	private long emplId;

	/** The project identifier. */
	private long projectId;

	/** The start date. */
	private Date dateFrom;

	/** The end date, could be NULL meaning that the employee still works on the project. */
	private Date dateTo;

	public EmployeeProjectTime(long emplId, long projectId, Date dateFrom, Date dateTo) {
		this.emplId = emplId;
		this.projectId = projectId;
		this.dateFrom = dateFrom;
		this.dateTo = dateTo;
	}

	public long getEmplId() {
		return emplId;
	}

	public void setEmplId(long emplId) {
		this.emplId = emplId;
	}

	public long getProjectId() {
		return projectId;
	}

	public void setProjectId(long projectId) {
		this.projectId = projectId;
	}

	public Date getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(Date dateFrom) {
		this.dateFrom = dateFrom;
	}

	public Date getDateTo() {
		return dateTo;
	}

	public void setDateTo(Date dateTo) {
		this.dateTo = dateTo;
	}

}
