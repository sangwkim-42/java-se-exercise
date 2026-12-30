package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {
	public static void main(String[] args) {
		try {
			System.out.println("< 객체 생성 >");
			Student st = new Student("2024000001", "김민수", "컴퓨터공학", 3);
			
			System.out.println("==============================================");
			System.out.println(st.getName());
			System.out.println("학번: " + st.getStudentId());
			System.out.println("전공: " + st.getMajor());
			System.out.println("학년: " + st.getGrade());
			System.out.println("==============================================");

			System.out.println("< Grade 변경 >");
			st.setGrade(6);	
			System.out.println(st.getName() + "의 학년이 " + st.getGrade() + "로 변경됨.");
		} catch(InvalidGradeException e) {
			System.err.println("Error: " + e.getMessage());
//			System.out.println("Error: " + e.getMessage());
		}
	}
}
