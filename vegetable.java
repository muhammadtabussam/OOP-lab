
abstract class sabzi{
    abstract void taste();
    public void color(){
        System.out.println("the color of the sabzi is green");
    }
}

class kadu extends sabzi{
    public void taste(){
        System.out.println("the taste of kadu is 2333");
    }
}
class bagan extends sabzi{
    public void taste(){
        System.out.println("the taste of the bagan is 434");
    }
}
public class vegetable {

    public static void main(String[] args){
     sabzi s = new bagan();
        s.color();
        kadu ka = new kadu();
        ka.taste();
        bagan ba = new bagan();
        ba.taste();
    }

    
    
}
