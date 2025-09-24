package com.springorm;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springorm.dao.LoginDao;
import com.springorm.entities.Login;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		System.out.println("Hello World!");
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springorm/config.xml");
//        System.out.println(context.getBeanDefinitionCount());
//        System.out.println(context.getBeanDefinitionNames());

		LoginDao loginDao = context.getBean("loginDao", LoginDao.class);

		System.out.println("----------Welcome to Hibernate ORM----------");

		BufferedReader br = new BufferedReader(new InputStreamReader1(System.in));
		boolean flag = true;
		while (flag) {
			System.out.println("Press 1 for inserting Login");
			System.out.println("Press 2 for display all Login");
			System.out.println("Press 3 for reading a single Login");
			System.out.println("Press 4 for delete a Login");
			System.out.println("Press 5 for update an existing Login");
			System.out.println("Press 6 for exiting");

			try {
				int decision = Integer.parseInt(br.readLine());
//				System.out.println(decision);
				switch (decision) {
				case 1:
//					insert login
					Login login = new Login();
					System.out.println("Enter Login Srno :");
					int srno = Integer.parseInt(br.readLine());
					System.out.println("Enter Login Name :");
					String name = br.readLine();
					System.out.println("Enter Login Username :");
					String username = br.readLine();
					System.out.println("Enter Login Password :");
					String password = br.readLine();
					System.out.println("Enter Login Usertype :");
					String userType = br.readLine();

					login.setSrno(srno);
					login.setName(name);
					login.setUsername(username);
					login.setPassword(password);
					login.setUserType(userType);

					int r = loginDao.insert(login);
					if (r > 0) {
						System.out.println("Inserted successfully : " + r);
					} else {
						System.out.println("Some error occured");
					}

					break;

				case 2:
//					display all logins
					break;

				case 3:
//					read a single login
					break;

				case 4:
//					delete a login
					break;

				case 5:
//					update an existing login
					break;

				case 6:
					flag = false;
					break;

				default:
					throw new Exception();
				}
			} catch (Exception ex) {
				System.out.println("invalid choice");
			}
		}

	}

}

class InputStreamReader1 extends InputStreamReader {

	public InputStreamReader1(InputStream in) {
		super(in);
		// TODO Auto-generated constructor stub
	}

}