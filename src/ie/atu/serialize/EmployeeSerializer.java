package ie.atu.serialize;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.*;

import ie.atu.flight.Employee;

public class EmployeeSerializer {
   private ArrayList<Employee> employees;
	
   private final String FILENAME = "employees.bin";	
   private File employeesFile;	
	
   // Default Constructor
   public EmployeeSerializer(){
      // Construct EmployeeList ArrayList
      employees = new ArrayList<Employee>();
     //Construct employeesFile using FILENAME constant
      employeesFile = new File(FILENAME);
      //creating the file
      try {
    	  if(employeesFile.createNewFile()) {
    		  System.out.println("File created: " + employeesFile.getAbsolutePath());
    	  }
    	  else {
    		  System.out.println("File already exists: " + employeesFile.getAbsolutePath());
    	  }
      }
      catch(IOException e) {
    	  System.out.println("Error creating file: "+employeesFile.getName());
      }

      // TODO Construct employeesFile and physically create the File
      
   }	


   /////////////////////////////////////////////////////////////
   // Method Name : add()                                     //
   // Return Type : void                                      //
   // Parameters : None                                       //
   // Purpose : Reads one Employee record from the user       //
   //           and adds it to the ArrayList called employees //
   /////////////////////////////////////////////////////////////
   public void add(){ 
      // Create an Employee object
      Employee employee = new Employee();
      // Read its details
      if(employee.read()) {
    	  employees.add(employee);
      } else {
    	  System.out.println("Add cancelled");
      }	
   }

   ///////////////////////////////////////////////////////
   // Method Name : list()                              //
   // Return Type : void                                //
   // Parameters : None                                 //
   // Purpose : Lists all Employee records in employees //
   ///////////////////////////////////////////////////////		
   public void list(){
      String employeesToList="";

      if(!employees.isEmpty()) {
         // for every Employee object in employees
         for(Employee tmpEmployee : employees) {
            // add it to employeesToList and
            employeesToList+=tmpEmployee;
            // add a newline
            employeesToList+="\n";
         }
			
         // Display employeesToList in a messageDialog
         JOptionPane.showMessageDialog(null, employeesToList, "EMPLOYEE LIST", JOptionPane.INFORMATION_MESSAGE);	
      }
      else
         // Display "No Employees stored..." in messageDialog
         JOptionPane.showMessageDialog(null, "No Employees to list.", "EMPLOYEE LIST", JOptionPane.INFORMATION_MESSAGE);	
   }	

   ////////////////////////////////////////////////////////////////
   // Method Name : view()                                       //
   // Return Type : Employee                                     //
   // Parameters : None                                          //
   // Purpose : Displays the required Employee record on screen  //
   //         : And returns it, or null if not found             //   
   ////////////////////////////////////////////////////////////////	
   public Employee view(){
      // TODO - Write the code for view()
     try {
    	 String input=JOptionPane.showInputDialog(null,"Enter the Employee Number to view:","View Employee", JOptionPane.QUESTION_MESSAGE);
    	 if(input==null) {
    		 return null;
    	 }
    	 int empNumber = Integer.parseInt(input);
    	 for (Employee e : employees) {
    		 if (e.getNumber() == empNumber) {
    			 JOptionPane.showMessageDialog(null,  e.toString(), "Employee Found", JOptionPane.INFORMATION_MESSAGE);
    			 return e;
    		 }
    	 }
    	 JOptionPane.showMessageDialog(null, "No employee found with number: " + empNumber, "Employee Not Found", JOptionPane.WARNING_MESSAGE);
    	 return null;
     }
     catch ( NumberFormatException e) {
    	 JOptionPane.showMessageDialog(null, "Invalid input. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
    	 return null;
     }
     catch ( Exception e) {
    	 JOptionPane.showMessageDialog(null,"An error occured: "+e.getMessage(),"error",JOptionPane.ERROR_MESSAGE);
    	 return null;	
     }
   }
  
	
   ///////////////////////////////////////////////////////////////////
   // Method Name : delete()                                        //
   // Return Type : void                                            //
   // Parameters : None                                             //
   // Purpose : Deletes the required Employee record from employees //
   ///////////////////////////////////////////////////////////////////	
   public void delete(){
      // TODO - Write the code for delete()
	   /*
      try {
    	  String input = JOptionPane.showInputDialog(null,"Enter the Employee Number to delete:", "Delete Employee",JOptionPane.QUESTION_MESSAGE);
    	  if(input==null) {
    		  return;
    	  }
    	  int empNumber = Integer.parseInt(input);
    	  for(Employee e : employees) {
    		  if(e.getNumber()==empNumber) {
    			  int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this employee?\n"+e,"Confirm Deletion",JOptionPane.YES_NO_OPTION);
    		  if(confirm == JOptionPane.YES_OPTION) {
    			  employees.remove(e);
    			  JOptionPane.showMessageDialog(null, "Employee deleted successfully!","Deleted",JOptionPane.INFORMATION_MESSAGE);
    		  }
    		  else {
    			  JOptionPane.showMessageDialog(null, "Deletion cancelled.","Cancelled",JOptionPane.INFORMATION_MESSAGE);
    		  }
    		  return;
    		  }
    	  }
    	  JOptionPane.showMessageDialog(null,"No employee found with number: "+empNumber, "Employee Not Found",JOptionPane.WARNING_MESSAGE);
      } catch(NumberFormatException e) {
    	  JOptionPane.showMessageDialog(null, "Invalid input. Please enter a valid number.", "error", JOptionPane.ERROR_MESSAGE);
      }*/
	   Employee emp=view();
	   if(emp != null) {
		   employees.remove(emp);
	   }
   }

   ///////////////////////////////////////////////////////////////
   // Method Name : edit()                                      //
   // Return Type : void                                        //
   // Parameters : None                                         //
   // Purpose : Edits the required Employee record in employees //
   ///////////////////////////////////////////////////////////////	
   public void edit(){
      // TODO - Write the code for edit()
	   /*
	   try {
		   String input=JOptionPane.showInputDialog(null,"Enter the Employee Number to edit:", "Edit Employee", JOptionPane.QUESTION_MESSAGE);
	   if(input == null) {
		   return;
	   }
	   int empNumber = Integer.parseInt(input);
	   for (Employee e : employees) {
		   if(e.getNumber()==empNumber) {
			   boolean updated = e.read();
			   if (updated) {
				   JOptionPane.showMessageDialog(null, "Employee updates successfully!","Success", JOptionPane.INFORMATION_MESSAGE);
			   }
			   else {
				   JOptionPane.showMessageDialog(null, "Edit cancelled","Cancelled", JOptionPane.INFORMATION_MESSAGE);
			   }
			   return;
		   }
	   }
	   JOptionPane.showMessageDialog(null, "No employee found with number: "+empNumber,"Employee Not Found",JOptionPane.WARNING_MESSAGE);
	   } catch(NumberFormatException e) {
		   JOptionPane.showMessageDialog(null, "invalid input. Please enter a valid number.", "Error",JOptionPane.ERROR_MESSAGE);
	   }catch(Exception e) {
		   JOptionPane.showMessageDialog(null, "An error occurred: "+ e.getMessage(), "Error",JOptionPane.ERROR_MESSAGE);
	   }*/
	   Employee emp=view();
	   if(emp != null) {
		   emp.read();
	   }
     
   }
	
   // This method will serialize the employees ArrayList when called, 
   // i.e. it will write employees to a file called employees.bin
   public void serializeEmployees(){
	   ObjectOutputStream os=null;
	   try {
		   //serialise the arraylist
		   FileOutputStream fileStream = new FileOutputStream(employeesFile);
		   os = new ObjectOutputStream(fileStream);
		   os.writeObject(employees);
		   os.close();	   
	   }
	   catch(FileNotFoundException e) {
		   System.out.println("Cannot open file " + employeesFile.getName() + ".");
	   }
	   catch(IOException e) {
		   System.out.println("Cannot write to " + employeesFile.getName() + ".");
	   }
      	
   }

   // This method will deserialize the Employees ArrayList when called, 
   // i.e. it will restore the employees ArrayList from the file employees.bin
   public void deserializeEmployees(){
      ObjectInputStream is=null;

      if( employeesFile.length() != 0) {	   // if there employeesFile is not empty	
    	  
         try {
            // Deserialize the ArrayList...
            FileInputStream fileStream = new FileInputStream(employeesFile);
				
            is = new ObjectInputStream(fileStream);
						
            employees = (ArrayList<Employee>)is.readObject();
          if(employees.size() != 0)
          {
        	  Employee.setNextNum(employees.getLast().getNumber()+1);
          }
            is.close();
         }
         catch(FileNotFoundException e){
            System.out.println("Cannot open file " + employeesFile.getName() + ".");
         }
         catch(IOException e){
            System.out.println("Cannot read from " + employeesFile.getName() + ".");
         }
         catch(ClassNotFoundException e){
            System.out.println("Employee class not found during deserialization.");
         }
         
      }
   }
}