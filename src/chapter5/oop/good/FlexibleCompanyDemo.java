package chapter5.oop.good;

import java.io.ObjectInputStream.GetField;
import java.util.ArrayList;
import java.util.List;

public class FlexibleCompanyDemo {
	public static void main(String[] args) {

//=======================================================================
//		Manager manager = new Manager("홍길동", 200, "인사부");
//		System.out.println(manager.getDepartment());
//
//		// Employee는 getDepartment에 관한 정보가 없음 
//		Employee manager2 = manager;		
//		manager2.getDepartment();
//		
//		// 형변환 하면 접근 가능
//		System.out.println(((Manager) manager2).getDepartment());
//=======================================================================
		List<Employee> emps = new ArrayList<Employee>();
		emps.add(new MereClerk("철수", 100));
		emps.add(new MereClerk("영희", 100));
		emps.add(new Manager("홍길동", 200, "인사부"));

		for (Employee emp : emps) {
			if (emp instanceof Manager) {
				System.out.println("부서명: " + ((Manager) emp).getDepartment() + " 관리자");
			}
			System.out.println(emp.getName() + "의 현재 월급은 " + emp.getSalary() + " 만원 입니다.");
			emp.manageSalary(10);
			System.out.println(emp.getName() + "의 올린 후의 월급은 " + emp.getSalary() + " 만원 입니다.\n");
		}
	}
}
