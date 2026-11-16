package com.laguagefundmental;

public class BugTracker {
	int bugId;
	String applicationName;
	String bugTitle;
	String severity;
	String priority;
	String status;
	String assignedDeveloper;
	
	
	int bugId() {
		return bugId;
	}
	String getApplicationName() {
		return applicationName;
	}
	
	String getBugTitle() {
		return bugTitle;
	}
	String getSeverity(){
		return severity;
	}
	String getPriority() {
		return priority;
	}
	String getStatus() {
		return status;
	}
	String getAssignedDeveloper() {
		return assignedDeveloper;
	}
	
	void getAssignedDeveloper(int bugId,String developerName) {
		assignedDeveloper = developerName;
		updateStatus("In development");
	}
	void updateStatus(String newstatus) {
		status = newstatus;
	}
	
	void display() {
		System.out.println("Bug Id :"+bugId());
		System.out.println("Application Name :"+getApplicationName());
		System.out.println("Bug Title :"+ getBugTitle());
		System.out.println("Severity :"+getSeverity());
		System.out.println("Priroity :"+ getPriority());
		System.out.println("Status :"+getStatus());
		System.out.println("Assigned Developer :"+getAssignedDeveloper());
	}
	

	public static void main(String[] args) {
		
		BugTracker b = new BugTracker();
		b.bugId = 5670;
		b.applicationName = "E Cart";
		b.bugTitle = "payment";
		b.severity = "High";
		b.priority = "High";
		b.status = "open";
		b.assignedDeveloper = "Not assigned";
		
		b.getAssignedDeveloper(101, "Hemanth");
		
		b.display();
		
		
		
		
	

	}

}
















