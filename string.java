import java.util.Scanner;
class expp{
    public static void main(String[] args) 
        {
        Scanner x=new Scanner(System.in);
        System.out.println("enter light colour");
        string b=x.nextline();
        switch(b)
        {
            case "red":
            System.out.println("stop");
            break;
            case "green":
            System.out.println("GO");
            break;
            case "yellow":
            System.out.println("ready");
            break;
            default:
            System.out.println("not exist");
            break;
        }
        
        }


        

    
}