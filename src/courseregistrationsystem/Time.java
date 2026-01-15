package courseregistrationsystem;

public class Time {
	private String day;
	private int startTime;
	private int endTime;
	
	public Time(String day, int startTime, int endTime) {
		
		this.day = day;
		this.startTime = startTime;
		this.endTime = endTime;
	}
	public String getDay() {
		return day;
	}
	public void setDay(String day) {
		this.day = day;
	}
	public int getStartTime() {
		return startTime;
	}
	public void setStartTime(int startTime) {
		this.startTime = startTime;
	}
	public int getEndTime() {
		return endTime;
	}
	public void setEndTime(int endTime) {
		this.endTime = endTime;
	}
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;   
	    if (!(obj instanceof Time)) return false;

	    Time t = (Time) obj;
	    return day.equals(t.day)
	        && startTime == t.startTime
	        && endTime == t.endTime;
	}

}

