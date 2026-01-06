interface bark 
{
void awaz();
}

class sound implements bark
{
public void awaz(){
System.out.println("bhawww bhaww");
}
}

public class Main {

public static void main (String args [])
{
sound d = new sound();
d.awaz();


}
}

