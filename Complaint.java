import java.io.*;
import java.util.*;
public class Complaint {
 
 private String cname;
 private String pname;
 private int priority;
 private boolean status;
 private long id;
 private long phone;
 
 public void register() {
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter\n1->Transformer malfunction in your street\nPhysical damages to the electric poles in your street\n2->Power Fluctuations in you building\nWiring issues in your Building\n3->Bill updation\n->Profile updation");
  int x = sc.nextInt();  
  switch(x) {
  case 1 : this.priority = 1;
           break;
  case 2 : this.priority = 2;
           break;
  case 3 : this.priority = 3;
           break;  
  }
  System.out.println("Enter your complaint");
  this.cname = sc.next();
  System.out.println("Enter your ID");
  this.id = sc.nextInt();
  System.out.println("Enter your name ");
  this.pname = sc.next();
  System.out.println("Enter your phone no.");
  this.phone = sc.nextLong();
  this.status = false;
 }
 
 
 public void display() {
  System.out.println("Complaint : "+this.cname);
  System.out.println("Person name : "+this.pname);
  System.out.println("Status : "+this.status);
  System.out.println("Priority : "+this.priority);
  System.out.println("ID : "+this.id);
  System.out.println("Phone : "+this.phone);
 }
 
 
 public void search(Complaint c[],String s) {
  try {
  boolean f= false;
  for(int i=0;i<c.length;i++) {
   if(c[i].pname.equalsIgnoreCase(s)) {
    c[i].display();
    f=true;
   }
  }
  if(!f){
   System.out.println("NO complaint with your name is registered");   
  }
  }
  catch (Exception e) {
   System.out.println("Exception is "+e);
  }
 }
 
 
 public void update(Complaint c[],int d) {
  try {
  Scanner sc = new Scanner(System.in);  
  System.out.println("Enter your ID");
  c[d].id = sc.nextInt();
  System.out.println("Enter your name ");
  c[d].pname = sc.next();
  System.out.println("Enter your phone no.");
  c[d].phone = sc.nextLong(); 
  }
  catch (Exception e) {
   System.out.println("Exception is "+e);
  }
 
 }
 
 
 public void status(Complaint c[],int d) {
  try {
  for(int i=0;i<c.length;i++) {
  if(c[i].id==d) {
   if(c[i].status) {
    System.out.println("Your complaint has been rectified ");
   } else {
    System.out.println("Your complaint has not been rectified");
   }
  } 
  }
  }
  catch (Exception e) {
   System.out.println("Exception is "+e);
  }
 }
 
 public void updateStatus() {
  this.status=true;
 }
 
 
 
 public void printAll(Complaint c[]) {
  for(int i=0;i<c.length;i++) {
   c[i].display();
  }
 }
 
 public void priority(Complaint c[]) {
  try {
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter \n1->Emergency complaints\n2->Urgent Complaints\n3->Regular Complaints");
  boolean f = false;
  int p = sc.nextInt();
  for(int i=0;i<c.length;i++) {
   if(c[i].priority==p) {
    c[i].display();
    f=true;
   }    
  }
  if(!f) {
   System.out.println("No Complaint with that priority found.");
  }
  }
  catch (Exception e) {
   System.out.println("Exception is "+e);
  }
 }
 
 
 public void read(Complaint c[]) {
  
  try {
  FileReader fr = new FileReader("text.txt");
  BufferedReader br = new BufferedReader(fr);
  String l;
  while((l=br.readLine())!=null) {
   System.out.println(l);
  }
  br.close();
  }
  catch(IOException e) {
   System.out.println("File Error!"+e);
  }
 }
  
 public void report(Complaint c[]) {
  try {
  FileWriter fw = new FileWriter("text.txt",true);
  
  for(int i=0;i<c.length;i++) {
   if(!c[i].status) {
    fw.write(c[i].cname+","+c[i].pname+","+c[i].priority+","+c[i].id);
   }
  }
  fw.close(); 
  }  
  
  catch(IOException e) {
   System.out.println("File Error!!"+e);
  }
 }

}