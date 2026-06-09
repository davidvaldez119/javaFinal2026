//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //System.out.printf("esta andando");
        Autor a1=new Autor("jose","deser","lapartedelaLora@gmail.com",'m');
        System.out.println(a1.toString());
        Libro l1=new Libro("javaFacil",560.00,25,a1);
        System.out.println(l1.toString());

    }
}