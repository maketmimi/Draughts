package core.helpers;

/**
 * @author Malek Altamimi
 * visit altamimi.ly for more info
 */
public final class NumbersHelpers {

    public static boolean isNumberInRange(int number, int from, int to){
        
        return number >= from && number <= to;
        
    }
 
    public static int readInteger(String message){
        
        System.out.print(message);
        
        int numberToRead;
        
        while (!Utils.systemIn.hasNextInt()){
            Utils.systemIn.nextLine(); // to skip line
            System.out.println("ERROR: invalid number");
            System.out.print(message);
        }
        
        numberToRead = Utils.systemIn.nextInt();
        Utils.systemIn.nextLine();
        
        return numberToRead;
    }
    
    public static int readIntegerInRange(String message, int from, int to){
        
        int numberToRead;
        
        while (!isNumberInRange((numberToRead = readInteger(message)), from, to)){
            
            System.out.println("ERROR: the input must be between " + from + " and " + to);
            
        }
        
        return numberToRead;
    }
    
    public static boolean isEven(int numberToCheck){
        
        return (numberToCheck % 2) == 0;
        
    }
    
    public static boolean isOdd(int numberToCheck){
        
        return !isEven(numberToCheck);
        
    }
    
}
