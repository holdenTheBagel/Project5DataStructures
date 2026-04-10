/**
* COP 3530: Project 5 – Hash Tables
* <p>
* The HashTable class creates the structure of hash table using nodes
* at each index.
*
* @author Holden M. Case
* @version 4/28/2025
*/
public class HashTable {
	private Node[] countries;
	
	/**
	 * Constructor for the Hash Table. It initializes the size
	 * of the hash array.
	 * 
	 * @param size is the size of the hash array.
	 */
	public HashTable(int size) {
		this.countries = new Node[size]; 
		// nonItem
	}
	
	/**
	 * Node class only used inside the HashTable class
	 */
	private class Node {
		
		String countryName;
		long population;
		long area;
		Node next;
		
		/**
		 * Default constructor for a Node
		 * 
		 * @param name is the name of the country
		 * @param population is the population of the country
		 * @param area is the area (in square kilometers) of the country
		 */
		public Node(String name, long population, long area) {
			this.countryName = name;
			this.population = population;
			this.area = area;
		}

		/**
		 * the printNode method prints the node's data points to the console.
		 */
		public void printNode() {
			double popDensity = (double) population / area;
			System.out.printf("%-40s %.4f%n", countryName, popDensity);
		}

	}
	
	/**
	 * The hashing function to determine a Node's index value.
	 * 
	 * @param name is the name of the country
	 * @return Node index value
	 */
	private int hash(String name) {
		int indexVal = 0;
		
		for (int i = 0; i < name.length(); i++) {
			char c = name.charAt(i);
			int unicode = (int) c;
			indexVal += unicode;
		}
		
		return indexVal % 257;
	}
	
	/**
	 * Inserts a node into the linked list at the proper position in the hash table based on country
	 * name string.
	 * 
	 * @param country is the name of the country
	 * @param population is the population of the country
	 * @param area is the area (in square kilometers) of the country
	 */
	public void insert(String country, long population, long area) {
		Node newNode = new Node(country, population, area);
		int index = hash(country);
		
		if (countries[index] == null) {
			countries[index] = newNode;
		} else {
			Node current = countries[index];
			while (current.next != null) {
				current = current.next;
			}
			current.next = newNode;
		}
	}
	
	/**
	 * Finds a country given the name of the country.
	 * 
	 * @param country is the name of the country
	 * @return the index value of the given country or -1 if not found
	 */
	public int find(String country) {
		int hashVal = hash(country);
		Node current = countries[hashVal];
		while (current != null) {
			if (current.countryName.equalsIgnoreCase(country)) {
				System.out.printf("%s is found at index %d with population density of %.4f\n",
                current.countryName, hashVal, (double) current.population / current.area);
				return hashVal;	
			}
			current = current.next;
		}
		
		System.out.println(country + " not found.");
		return -1;
	}
	
	/**
	 * Finds and deletes the country of the
	 * given name from the hash table.
	 * 
	 * @param country is the country to be deleted
	 */
	public void delete(String country) {
		int hashVal = hash(country);
		Node current = countries[hashVal];
		Node previous = null;
		while (current != null) {
			if (current.countryName.equalsIgnoreCase(country)) {
				if (previous == null) {
					countries[hashVal] = current.next;
				} else {
					previous.next = current.next;
				}
				System.out.println("Deleted : " + country); 
				return;
			}
			previous = current;
			current = current.next;
		}
		System.out.println("Did not find " + country);
	}
	
	/**
	 * Prints the Hash Table to the console.
	 */
	public void display() {
		System.out.println("\nTable Contents: ");
		for (int i = 0; i < countries.length; i++) {
			System.out.print(i + ". ");
			if (countries[i] == null) {
				System.out.print("Empty\n");
			} else {
				Node current = countries[i];
				while (current != null) {
					current.printNode();
					current = current.next;
				}
			
			}
		}
	}
	
	/**
	 * Finds and prints the number of empty cells 
	 * and collisions in the Hash Table.
	 */
	public void printEmptyAndCollidedCells() {
		int empty = 0;
		int collisions = 0;
		
		for (int i = 0; i < countries.length; i++) {
			if (countries[i] == null) {
				empty++;
			} else {
				Node current = countries[i];
				int nodes = 0;
				while (current != null) {
					nodes++;
					current = current.next;
				}
				if (nodes > 1) {
					collisions++;
				}
			}
		}
		System.out.println("There are " + empty + " empty cells and " + collisions + " collisions in the hash table.");
	}

}
