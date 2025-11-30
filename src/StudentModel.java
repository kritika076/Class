/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pande
 */
public class StudentModel {
    private String lmuId;
    private String fullName;
    private String program;
    private String contact;
    private int age;
    
    public StudentModel(String lmuId,String fullName,String program,String contact,int age){
        this.lmuId=lmuId;
        this.fullName=fullName;
        this.program=program;
        this.contact=contact;
        this.age=age;  
    }
    public String getLmuId(){
      return lmuId;
    }
    public void setLmuId(String lmuId){
        this.lmuId=lmuId;
    }
    public String getFullName(){
      return fullName;
    }
    public void setFullName(String fullName){
        this.fullName=fullName;
    }
    public String getProgram(){
      return program;
    }
    public void setProgram(String program){
       this.program=program;
    }
    public String getContact(){
      return contact;
    }
    public void setContact(String contact){
        this.contact=contact;
    }
    public int getAge(){
      return age;
    }
    public void setAge(int age){
        this.age=age;
    }
    
    
    
    
    
}
