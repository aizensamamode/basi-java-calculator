import java.util.Scanner;
class calculator{
    static int minus(int firstnum, int second){
         System.out.println("\n\n"+firstnum +" - "+ second);
        firstnum -= second;
        return firstnum;
        
    }
    static int multiply(int firstnum, int second){
         System.out.println("\n\n"+firstnum +" - "+ second);
        firstnum *= second;
        return firstnum;
        
    }
    static int divide(int firstnum, int second){
         System.out.println("\n\n"+firstnum +" - "+ second);
        firstnum /= second;
        return firstnum;
        
    }
    static int plus(int firstnum, int second){
         System.out.println("\n\n"+firstnum +" - "+ second);
        firstnum += second;
        return firstnum;
        
    }

    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("CALCULATOR");
        System.out.print("Press the first  number \n\n");
        int first = scan.nextInt();
        scan.nextLine();
        System.out.print(first + "\n\n TYPE WHAT TO DO \n + \n / \n * \n - \n\n");
        
        String data_type = scan.nextLine();

        if (data_type.equalsIgnoreCase("-")) {
            System.out.print(first +" - ");
            int second = scan.nextInt();
            System.out.println(minus(first, second)); 
        }

        if (data_type.equalsIgnoreCase("*")) {
            System.out.print(first +" * ");
            int second = scan.nextInt();
            System.out.println(multiply(first, second)); 
        }

        if (data_type.equalsIgnoreCase("/")) {
            System.out.print(first +" / ");
            int second = scan.nextInt();
            System.out.println(divide(first, second)); 
        }

        if (data_type.equalsIgnoreCase("+")) {
            System.out.print(first +" + ");
            int second = scan.nextInt();
            System.out.println(plus(first, second)); 
        }
        
       

    }
}