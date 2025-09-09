package com.movie;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.movie.serviceimpl.MovieDAO;
import com.movie.serviceimpl.TicketDAO;

@Component
public class User {
	
	@Autowired
	private MovieDAO mdao;
	
	@Autowired
	private TicketDAO tdao;
	
	public void userOps() {
		
		boolean flag = true;
		int choice;
		Scanner sc = new Scanner(System.in);
		
		while(flag) {
			System.out.println("--------------\nWelcome User\n--------------");
			System.out.println("1: Check ticket availability");
			System.out.println("2: Book the ticket");
			System.out.println("3: Exit");
			
			try {
				choice = sc.nextInt();
				sc.nextLine();
				
				switch(choice) {
					case 1: {
						mdao.checkAllMovie();
						break;
					}
					
					case 2:{
						System.out.println("Enter the movie name");
						String name = sc.nextLine().trim();
						name = name.toLowerCase();
						System.out.println("Enter the number of tickets");
						int num ;
						try {
							num = sc.nextInt();
							sc.nextLine();
							
							try {
								mdao.checkMovieByNameAndCount(name, num);
								mdao.updateMovie(name, num);
								
							}catch(Exception e) {
								System.out.println("Please choose a valid movie");
							}
							
						}catch(Exception ex) {
							System.out.println("Please enter valid number");
							sc.nextLine();
						}
					}
					case 3: {   
	                    flag = false;
	                    System.out.println("👋 Exiting User Menu...");
	                    break;
	                }
					default: {
	                    System.out.println("Please enter 1, 2 or 3");
	                }
				}
				
				
			}catch(Exception e) {
				System.out.println("Please enter 1 or 2");
				sc.nextLine();
			}
		}
		
	}
}

