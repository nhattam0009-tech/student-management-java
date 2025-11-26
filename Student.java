public class Student {
    private String id;
    private  String name;
    private String address;
    private  String note;
    
    private  double math;
    private double physics;
    private double chemistry;
    private double english;
    private double history;
    private  double geography;
    
    public Student(String id, String  name,String address, String note, double math,double physics, double chemistry, double english, double history, double geography) {
        this.id = id;
        this.name= name;
        this.address = address;
        this.note= note;
        this.math= math;
        this.physics= physics;
        this.chemistry= chemistry;
        this.english= english;
        this.history= history;
        this.geography =geography;
    }
    
    public String getid() { return id; }
    public String getname() { return name; }
    public String getaddress() { return address; }
    public String getnote() { return note; }
    public double getmath() { return math; }
    public double getphysics() { return physics; }
    public double getchemistry() { return chemistry; }
    public double getenglish() { return english; }
    public double gethistory() { return history; }
    public double getgeography() { return geography; }
    
    public void setid(String id) { this.id =id; }
    public void setname(String name) { this.name=name; }  
    public void setaddress(String address) { this.address =address; }
    public void setnote(String note) { this.note =note; }
    
    public void setmath(double math) {this.math = math; }
    public void setphysics(double physics) {this.physics = physics; }
    public void setchemistry(double chemistry) {this.chemistry = chemistry;}
    public void setenglish(double english) {this.english = english; }
    public void sethistory(double history) {this.history= history; }
     public void setgeography(double geography) {this.geography= geography;}

    Object getId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String getpos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void setPos(int parseInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
     
}
    
           
    
        
        
