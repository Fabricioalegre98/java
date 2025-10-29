import java.util.ArrayList;
import java.util.List;

public class TestArrayList {
public static void main(String[]args){
    List <String> test = new ArrayList<String>();
    String s = "hola";
    test.add("String");
    test.add(s);
    test.add(s+s);
    System.out.println(test.size());
System.out.println(test.contains("42"));
    System.out.println(test.contains("hola, hola"));
    test.remove("hola");
    System.out.println(test.size());
}


    
}
