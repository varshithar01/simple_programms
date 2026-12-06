public class str {
    public static void main(String[] args){
        char[] name = new char[]{'v','a','r','s','h','a'};
        int i=0;
        char temp;
        int j = name.length -1;

        while(i<j){
            temp=name[i];
            name[i]=name[j];
            name[j]=temp;
            i++;
            j--;
        
        }
        System.out.println(name);
        System.out.println(new String(name));

        

    }
    
}
