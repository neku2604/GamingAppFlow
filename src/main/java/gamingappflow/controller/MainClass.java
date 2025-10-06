package gamingappflow.controller;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

import org.hibernate.Hibernate;

import gamingappflow.dao.RandomNumberGenerator;
import gamingappflow.dao.hibernateLogic;
import gamingappflow.dto.Player;
import gamingappflow.services.AES;

public class MainClass 
{

	public static void main(String[] args) throws IOException 
	{
	
		Scanner sc=new Scanner(System.in);
		hibernateLogic logic=new hibernateLogic();
		boolean flag=true;
		while(flag)
		{
			System.out.println("1.Play the Game\n2.Fetch Object\n3.Delete Objct\n4.Update Object\n5.exit\nEnter the valid option");
			switch(sc.nextInt())
			{
			case 1:{
						Player p=new Player();
						Scanner sc3 =new Scanner(System.in);
						System.out.println("ENTER NAME");
						p.setName(sc3.nextLine());
						System.out.println("ENTER AGE");
						int age=sc.nextInt();
						if(age<18)
						{
							System.out.println("I'm Sorry you are not allowed to play");
							break;
						}else {
							p.setAge(age);
						
						System.out.println("ENTER MAIL ID");
						p.setEmail(sc.next());
						System.out.println("ENTER PASSWORD");
						p.setPassword( AES.encrypt(sc.next(), "77"));
			
						System.out.println("ENTER THE IMAGE PATH");
						Scanner sc2=new Scanner(System.in);
						
						FileInputStream stream=new FileInputStream(sc2.nextLine());
						byte[] arr=new byte[stream.available()];
						stream.read(arr);
						p.setImage(arr);
						
						System.out.println("ENTER PHONE NUMBER");
						p.setPhNumber(sc.nextLong());
						//-----------------------------------------
						System.out.println("ENTER THE AMOUNT TO DEPOSITE");
						double depostedAmount=sc.nextDouble();
						p.setDepositAmount(depostedAmount);
						System.out.println("ALL THE BEST");
						RandomNumberGenerator generator=new RandomNumberGenerator();
						int[] randomNumbers =generator.generator();
//						System.out.println(Arrays.toString(randomNumbers));
						double amountPreMatch=depostedAmount /3;
						double totalEarnedAmount=0;
						double profit=0;
						for (int i = 0; i <=2; i++) 
						{
							System.out.println("ENTER NUMBER");
							int no1=sc.nextInt();
							if(no1==randomNumbers[i])
							{
								profit=profit+amountPreMatch;
								System.out.println("Congratulations buddy");
							}else {
								depostedAmount=depostedAmount-amountPreMatch;
								System.out.println("oops wrong guess");
							}
							
							
						}
						
						totalEarnedAmount=profit+depostedAmount;
						p.setProfit(profit);
						p.setTotalearnedAmount(totalEarnedAmount);
			
					
						logic.addObject(p);
						
						
						
				
					}
			}
			break;
			case 2:{
				System.out.println("Enter mail to fetch the details");
				logic.fetchObject(sc.next());
			}
			break;
			case 3:{
				System.out.println("Enter mail to delte the object");
				logic.deleteObject(sc.next());
			}
			break;
			
			case 4:{ 
				System.out.println("Enter email");
				String email=sc.next();
				System.out.println("Enter new Name");
				Scanner sc2=new Scanner(System.in);
				String newName=sc2.nextLine();
				logic.updateObject(email, newName);
			}
			break;
			case 5:{
				System.out.println("Thank You");
				flag=false;
			}
			break;
			default:{
				System.out.println("Invalid Option");
			}
					
			
			}
		
					

		}
	}
}
