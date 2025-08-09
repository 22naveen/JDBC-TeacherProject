package teacherOperations;

public class Teacher {
	private int id;
	private String Name;
	private String subject;
	public Teacher(int id, String name, String subject) {
		super();
		this.id = id;
		this.Name = name;
		this.subject = subject;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	@Override
	public String toString() {
		return "Teacher [id=" + id + ", Name=" + Name + ", subject=" + subject + "]";
	}
	

}
