package com.movie;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.movie.entity.Movie;
import com.movie.serviceimpl.MovieDAO;

@Component
public class Admin {
	
	@Autowired
	private Movie m;
	
	@Autowired
	private MovieDAO mdao;
	
	public void adminOps() {
		Scanner sc = new Scanner(System.in);
		int choice;
		System.out.println("Enter the adminID");
		String id = sc.nextLine();
		System.out.println("Enter the password");
		String pass = sc.nextLine();
		
		boolean flag = true;
		while(flag) {
			if(id.equals("admin")&&pass.equals("password")) {
				System.out.println("---------------------\nWelcome Admin\n---------------------");
				
				System.out.println("1: Add a new Movie");
				System.out.println("2: Exit");
				
				try {
					choice = sc.nextInt();
					sc.nextLine();
					
					switch(choice) {
						case 1: {
							System.out.println("Enter the movie name");
							String name = sc.nextLine();
							int t_no;
							System.out.println("Enter the available tickets");
							try {
								t_no = sc.nextInt();
								sc.nextLine();
								
								m.setName(name);
								m.setTickets(t_no);
								
								mdao.addNewMovie(m);
							}catch(Exception ex) {
								System.out.println("Please enter number value");
								sc.nextLine();
							}
							
						}break;
						
						case 2: {
							flag = false;
							break;
						}
						
						default: System.out.println("Wrong input");
						
					}
				}catch(Exception e) {
					System.out.println("Please choose 1 or 2");
					sc.nextLine();
				}
			}
			else {
				System.out.println("Wrong login credentials");
				break;
			}
		}
	}
}
