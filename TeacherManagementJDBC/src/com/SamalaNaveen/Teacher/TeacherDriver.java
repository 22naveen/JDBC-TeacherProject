package teacherOperations;

import java.util.Scanner;

public class TeacherDriver {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	boolean falg=true;
	while (falg) {
		System.out.println("Enter The Option");
		System.out.println("1.Inset Teacher");
		System.out.println("2.Update Teacher");
		System.out.println("3.Find Teacher");
		System.out.println("4.Delete Teacher");
		System.out.println("5.Exit");
		System.out.println("-----------------");
		
		
		int key=sc.nextInt();
		
		switch (key) {
		case 1:{
			System.out.println("Enter id");
			int id=sc.nextInt();
			System.out.println("Enter name");
			String name=sc.next();
			System.out.println("Enter Subject");
			String subject=sc.next();
			
			Teacher t1=new Teacher(id,name,subject);
			TeacherDAO.saveTeacher(t1);
		}
			break;
        case 2:{
        	System.out.println("Enter id:");
        	int id=sc.nextInt();
        	System.out.println("Enter name:");
        	String name=sc.next();
        	System.out.println("Enter subject:");
        	String subject=sc.next();
        	TeacherDAO.updateTeacher(id,name,subject);
        	System.out.println("Teacher Updated");
        	
        	
        	
        }
			
			break;
        case 3:{
        	System.out.println("Enter id");
        	int id=sc.nextInt();
        	Teacher t=TeacherDAO.getTeacherObject(id);
        	System.out.println(t);
        }
			
			break;
        case 4:{
        	System.out.println("Enter Teacher id to Delete");
        	int id=sc.nextInt();
        	TeacherDAO.deleteTeacher(id);
        	System.out.println("Teacher Deleted");
        }	
	        break;
        case 5:
	        falg=false;
	        System.out.println("Thank you");
	        break;

		default:
			System.out.println("Invalid Input");
			break;
		}
		
	}
}
}
