package data;

import java.util.Scanner;

public class studentList {

    private Student[] list;
    private int count;

    public studentList(int size) {
        this.list = new Student[size];
        this.count = 0;
    }
    Scanner sc = new Scanner(System.in);
    
    public void addStudent(Student stu){
     if(count>=list.length){
         System.out.println("full array");
     return ;
     }   
     
     this.list[count++]=stu;
        System.out.println("successfull!!");
    }
    
    public void findStudentByName(){
        System.out.println("please input name:");
        String searchName = sc.nextLine();
        
        for (int i = 0; i < count; i++) {
            if(list[i].getName().equalsIgnoreCase(searchName)){
                list[i].displayInfo();
                System.out.println("search successfull!");
            }
        }
    }
    
    public void updateGpAByName(){
        double newGpa;
        
        System.out.println("enter a name of Student");
       String searchName = sc.nextLine();
       
        for (int i = 0; i < count; i++) {
            
            if(list[i].getName().equalsIgnoreCase(searchName)){
            list[i].displayInfo();
                System.out.println("enter value of new GPA");
                newGpa = sc.nextDouble();
            list[i].setGpa(newGpa);
                System.out.println("success!!");
                break;
            }
            
        }
    }
    public void deleteStudentByName(){
        System.out.println("input name to delete");
        String nameDelete = sc.nextLine();
        
        for (int i = 0; i < count ; i++) {
            if(list[i].getName().equalsIgnoreCase(nameDelete)){
            list[i].displayInfo();
            
                for (int j = i; j < count -1; j++) {
                    
                    this.list[j] = this.list[j+1];
                }
                
                this.list[count -1] = null;
                
                count --;
                System.out.println("successfull");
                break;
                
            }
        }
    }
    
    public void showAllStudent(){
       
        for (int i = 0; i < count; i++) {
            list[i].displayInfo();
        }
    }
}
