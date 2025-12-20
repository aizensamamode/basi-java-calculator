
import java.util.Scanner;
class Calculator{
    static int minus(int firstnum, int second){
         System.out.println("\n\n"+firstnum +" - "+ second);
        int result = firstnum - second;
        return result;
        
    }
    static int multiply(int firstnum, int second){
         System.out.println("\n\n"+firstnum +" * "+ second);
        int result = firstnum * second;
        return result;
        
    }
    static int divide(int firstnum, int second){
         System.out.println("\n\n"+firstnum +" / "+ second);
        int result = firstnum / second;
        return result ;
        
    }
    static int plus(int firstnum, int second){
         System.out.println("\n\n"+firstnum +" + "+ second);
        int result = firstnum + second;
        return result;
        
    }

    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("CALCULATOR");
        System.out.print("Press the first  number \n\n");
        int first = scan.nextInt();
        scan.nextLine();
        System.out.print(first + "\n\n TYPE WHAT TO DO \n + \n / \n * \n - \n\n");
        
        String data_type = scan.nextLine();




        switch (data_type.toLowerCase()){
            case "+" :
               System.out.print(first +" + ");
               int second = scan.nextInt();
               System.out.println(plus(first, second));
                break;
            case "/" :
                 
                 System.out.print(first + " / ");
    int second1;
    do {
        second1 = scan.nextInt();
        if (second1 == 0) System.out.println("No, you can't enter 0. Enter again:");
    } while (second1 == 0);

    System.out.println(divide(first, second1));

              
                break;
            case "*" :
               System.out.print(first +" * ");
               int second2 = scan.nextInt();
               System.out.println(multiply(first, second2)); 
                break;
            case "-" :
                System.out.print(first +" - ");
                int second3 = scan.nextInt();
                System.out.println(minus(first, second3)); 
                break;
        }



       

    }
}