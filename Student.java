
package data;


public class Student {
     private String name;
     private double gpa;

  
     public Student(String name,double gpa){
     this.gpa = gpa;
     this.name = name;
     
     }

    public double getGpa() {
        return gpa;
    }
   
     
     public String getName(){
     return name;
     
     }

    public void setName(String name) {
        this.name = name;
    }
     
       
    public void setGpa(double gpa) {
        if(gpa>=0.0 || gpa<=4.0){
        this.gpa = gpa;
        }else {
            System.out.println("invalid score!!!!");
        }
    }

    
  public void displayInfo(){
      System.out.printf("{Name]%-6s|[GPA]%-6.2f\n",name,gpa);
  }
     
   
     
}
