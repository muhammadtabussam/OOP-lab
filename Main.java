 class Computer {
    String companyname;
    float price;
    void display(String a,float m,String p,String w){
        System.out.println("computer company is" + a);
        System.out.println("computer price is "+ m);
    }
}
  class dekstop extends Computer {
   String color;
   float monitorsize;
   String prossertype;
   void display(String a,float m,String p,String w){
    System.out.println("color of computer"+a);
    System.out.println("moniter size of a computer"+m);
    System.out.println("computer prosser type"+p);
   }
   }
 class laptop extends Computer{
   String color;
   float size;
   float weight;
   String prossertype;
   void display(String a,float m,String p,String w ){
    System.out.println("color of laptopo"+a);
    System.out.println("moniter size of a laptop"+m);
    System.out.println(" prosser type of laptop"+p);
    System.out.println("weight of laptop"+w);
   }
 }
 public class Main{
  public static void main(String[] args) {
   
    Computer d= new dekstop();
    d.display("black", 120.0f, "large", "i7"); 
     }
 }