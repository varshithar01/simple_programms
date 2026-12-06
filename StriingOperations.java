import java.util.Scanner;

public class StriingOperations {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter full name:");
        String name=sc.nextLine();

        String[] parts=name.split(" ");
        double l=(parts.length-1)/2.0;
        
        if(l%1==0){
        System.out.println("First Name= "+parts[0]);
        System.out.println("Last Name= "+parts[parts.length-1]);
        System.out.println("Middle Name= "+parts[(int)l]);
        }

        else{
            System.out.println("First Name= "+parts[0]);
            System.out.println(("Last Name= "+parts[parts.length-1]));
            System.out.println("Middle Name= no middle name");

        }
        int count=0;
        for(char c:name.toLowerCase().toCharArray()){
            if("aeiou".indexOf(c)!=-1)
            count++;
        }
            System.out.println("Number of vowels in name: "+count);
        
        sc.close();
    

        
    }
    
}
