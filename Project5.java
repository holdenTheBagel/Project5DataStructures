import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
* COP 3530: Project 5 – Hash Tables
* <p>
* The Project5 class reads a .csv file with data about 127 countries.
* Each line in the file is stored in a Node object in a Hash Table. From there, a user can choose from 
* 5 different methods:
* <p>
* 	1) Print hash table.
* 	2) Delete a country of a given name.
* 	3) Insert a country of its name, population, and area.
* 	4) Search and print a country and its population density for a given name.
* 	5) Print numbers of empty cells and collided cells.
* 	6) Exit
*
* @author Holden M. Case
* @version 4/28/2025
*/
public class Project5 {
	
	/**
	 * Default constructor (not used).
	 */
	public Project5() {
		
	}
	
	/**
	* The main method of the program is responsible for prompting the
	* user for the data file and repeatedly reading menu input values.
	* A call to the appropriate method is made for each input value, or
	* the program is exited if 6 is entered.
	*
	* @param args is user input from the console.
	*/
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int input = 0;
		String fileName;
		System.out.println("Enter filename:");
		fileName = in.next();
		HashTable table = readData(fileName);
		
		boolean exit = false;
		
		while (!exit) {
			boolean validInput = false;
			printMenu();
			while (!validInput) {
				try {
					input = in.nextInt();
					if (input >= 1 && input <= 6) {
						validInput = true;
					} else {
						System.out.println("Invalid choice! Enter 1-6: ");
					}
				} catch (InputMismatchException e) {
					System.out.println("Invalid choice! Enter 1-6: ");
					in.next();
				}
				
			}
						
			if (input == 1) {
				table.display();
			}
			
			else if (input == 2) {
				in.nextLine();
				System.out.println("Enter Country Name: ");
				String name = in.nextLine();
				table.delete(name);
			}
			
			else if (input == 3) {
				in.nextLine();
				String[] data = new String[3];
				System.out.println("Enter Name: ");
				data[0] = in.nextLine();
				System.out.println("Enter Population: ");
				data[1] = in.nextLine();
				System.out.println("Enter Area: ");
				data[2] = in.nextLine();
				
				table.insert(data[0], Long.parseLong(data[1]), Long.parseLong(data[2]));
			}
			
			else if (input == 4) {
				in.nextLine();
				System.out.println("Enter country name: ");
				String name = in.nextLine();
				table.find(name);
				
			}
			else if (input == 5) {
				table.printEmptyAndCollidedCells();

			}		

			else {
				exit = true;
			}
			
		}
		in.close();

	}
	
	/**
	* The readData method is responsible for reading the data from a
	* .csv file and populating a Hash Table with said data.
	*
	* @param fileName is the name of the .csv file to be read.
	* @return HashTable populated with the appropriate data.
	*/
	public static HashTable readData(String fileName) {
		String[] data = new String[127];
		HashTable table = new HashTable(257);
		String line;
		int index = 0;
		try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
			reader.readLine();
			while ((line = reader.readLine()) != null) {
				data = line.split(",");
				//Country country = new Country(data[0], data[1], Integer.parseInt(data[2]), 
				//Float.parseFloat(data[3]), Double.parseDouble(data[4]), Double.parseDouble(data[5]));
				table.insert(data[0], Long.parseLong(data[2]), Long.parseLong(data[4]));
				index++;
			}
			System.out.println("There were " + index + " records read to build a hash table.");
		} catch (IOException e) {
			e.printStackTrace();
		}
		return table;
	}
	
	/**
	* The printMenu method, as the name suggests, prints
	* the menu options for the user to choose from.
	*
	*/
	public static void printMenu() {
			
			System.out.println();
			System.out.println("1) Print hash table\r\n"
					+ "2) Delete a country of a given name\r\n"
					+ "3) Insert a country of its name, population, and area\r\n"
					+ "4) Search and print a country and its population density for a given name.\r\n"
					+ "5) Print numbers of empty cells and collided cells\r\n"
					+ "6) Exit");
		}

}
