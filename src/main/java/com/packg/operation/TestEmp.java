package com.packg.operation;

import java.util.Scanner;

public class TestEmp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Operations op=new Operations();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your choice "+"\n1) Save Employee"+"\n2) Update Employee"
		+"\n3) Get Employee"+"\n4) Get_By_ID Employee"+"\n5) Delete Employee");
		int ch=sc.nextInt();
		switch (ch) {
		case 1:
			op.saveEmp();
			break;
		case 2:
			op.updateEmp();
			break;
		case 3:
			op.getEmp();
			break;
		case 4:
			op.getbyIDEmp();
			break;
		case 5:
			op.deleteEmp();
			break;
		case 6:
			System.exit(0);
			break;
		
		}

	}

}
