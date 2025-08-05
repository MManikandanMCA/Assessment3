package assessment3;

import java.util.Scanner;  


//create a book class
class Book{
	private int bookId;
	private String title;
	private String author;
	private boolean isavailable;
	// constructor 
	Book(int id, String title,String author){
		this.bookId=id;
		this.title=title;
		this.author=author;
		this.isavailable=true;
	}
	
	//Encapsulation 
	//get id 
	public int getId() {
		return bookId;
	}
	//setauthor method for use replace author
	public String setauthor(String authorname) {
		this.author=authorname;
		return author;
	}
	//setitle method for use replace book name
	public String settitle(String bookname) {
		this.title =bookname;
		return title;
	}
	//method for display data
	public void display() {
		String yesorno ;
		if (isavailable) {
			yesorno="Yes";
		}else {
			yesorno="No";
		}
		System.out.println();
		System.out.println("Book Id: "+bookId);
		System.out.println("Book Title: "+title);
		System.out.println("Book Author: "+author);
		System.out.println("Book Available: "+yesorno);
		System.out.println();
	}
}
//create a library class
class library{
	private Book[] books; //create a array for book class
	private int count;
	//library constructor 
	public library(int storeSize) {
		this.books =new Book[storeSize]; //set a size for array
		count=0;
	}
	//Add book method with book class parameter
	public void addbook(Book book) {
		if (count<books.length) { //check available place in array 
			books[count++] = book;   //books[1] = {1,"java","james gowsling"}
			System.out.println("Book Added Successfully...");
		}else {
			System.out.println("Book is fulled");
		}
	}
	//display method
	public void displaybook() {
		if(count == 0) {
			System.out.println("No books available");
		}else {
			for(int i=0;i<count;i++) {
				books[i].display();   //feed a books[i] for display method
			}
		}
	}
	//search method
	public Book searchbook(int id) {
		for(int i=0;i<count;i++) {
			if (books[i].getId() == id) {
				return books[i];			
			}
		}
		return null;
	}
//delete method
	public void deletebook(int id) {
		for(int i=0;i<count;i++) {
			if(books[i].getId() == id) {
				for(int j=i;j<count-1;j++) {
					books[j]=books[j+1];   //skip the books[i] 
				}
				count--;
				System.out.println("Book Removed Successfully.. ");
				return;
			}
		}
		System.out.println("Book not found");
	}
	//replace method
	public void replacebook(int bookId, String bookname, String authorname) {
		if (count > 0) {
			for(int i=0;i<count;i++) {
				 if(books[i].getId() == bookId) {
					 books[i].setauthor(authorname);
					 books[i].settitle(bookname);
				 }
			 }
			System.out.println("Book details replaced successfully..");
			
		}else {
			System.out.println("Book not available");
		}
		
	}
}
//main class
public class BookManagementSystem {
	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		library obj= new library(50);  
		while(true) {
			//get a data from user
			System.out.println();
			System.out.println("Press 1 Add Book");
			System.out.println("Press 2 Display Book");
			System.out.println("Press 3 Search Book");
			System.out.println("Press 4 Remove Book");
			System.out.println("Press 5 Replace book details");
			System.out.println("Press 6 Exit");
			System.out.println("Now press any one number(1 to 5)");
			int inputnum = input.nextInt();
			System.out.println();
			switch(inputnum) {
			case 1:
				//add
				System.out.println("Enter the book id");
				int id=input.nextInt();
				input.nextLine();
				System.out.println("Enter the book title");
				String title=input.nextLine();
				System.out.println("Enter the book author");
				String author=input.nextLine();
				Book newbook=new Book(id, title, author);
				obj.addbook(newbook);
				break;
			case 2:
				//display
				obj.displaybook();
				break;
			case 3:
				//search
				System.out.println("Enter book id : ");
				int searchid =input.nextInt();
				Book foundid = obj.searchbook(searchid);
				if(foundid != null) {
					foundid.display();
				}else {
					System.out.println("Book not available");
				}
				break;
			case 4:
				//delete
				System.out.println("Enter a book id for remove book");
				int removeid = input.nextInt();
				obj.deletebook(removeid);
				break;
			case 5:
				//replace
				System.out.println("Enter a book id for replace details");
				int replaceid =input.nextInt();
				Book replacebook = obj.searchbook(replaceid);
				if(replacebook != null) {
					System.out.println("ReEnter a book title ");
					String booktitle = input.next();
					System.out.println("ReEnter a author name ");
					String bookauthor = input.next();
					obj.replacebook(replaceid, booktitle, bookauthor);
				}else {
					System.out.println("The book id is not found");
				}
				break;
				
			case 6:
				//exit loop
				System.out.println("Exit successfully..");
				return;
//				break;
			default:
				System.out.println("Invalid number pressed try again.. ");
			
			}
		}
		
	}
}
