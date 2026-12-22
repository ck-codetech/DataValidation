import java.util.Scanner;
public class DataValidation{
    public static void main(String[]args) {
        Scanner scan= new Scanner(System.in);
        
        System.out.println("Welcome to the 'Account Creator'!");
        
        while(true){
            int count = 0;
            
            System.out.print("Enter your first name: \n");
            String fname = scan.nextLine();
            for (int i = 0; i < fname.length(); i++){
                if((fname.charAt(i) > 96 && fname.charAt(i) < 123) || (fname.charAt(i)) > 64 && fname.charAt(i) < 123 ){
                    if(fname.length() >= 2){
                        count++;
                        }
                }
            }
            
            if(count == fname.length()){
                break;
            }else{
                System.out.println("Error! The first name has to be letters.");
            }
            
        }
        
        while(true){
            int count = 0;
            
            System.out.print("Enter your last name: \n");
            String lname = scan.nextLine();
        
            for (int i = 0; i < lname.length(); i++){
                if((lname.charAt(i) > 96 && lname.charAt(i) < 123) || (lname.charAt(i)) > 64 && lname.charAt(i) < 123 ){
                    count++;
                }
            }
            
            if(count == lname.length()){
                break;
            }else{
                System.out.println("Error! The last name has to be letters.");
            }
        }
        
        while(true){
            int count = 0;
            
            System.out.print("Enter your zip code: \n");
            String zcode = scan.nextLine();
        
            for (int i = 0; i < zcode.length(); i++){
                if((zcode.charAt(i) >= 48 && zcode.charAt(i) <= 57)){
                    count++;
                }
            }
            
            if(zcode.length() == 5 && count == 5){
                break;
            }else{
                System.out.println("Error! The zip code has to be 5 numbers long.");
            }
        }
        
        
        while(true){
            int count = 0;
            
            System.out.print("Enter your birth year: \n");
            String birthyear = scan.nextLine();
        
            for (int i = 0; i < birthyear.length(); i++){
                if((birthyear.charAt(i) >= 48 && birthyear.charAt(i) <= 57)){
                    count++;
                }
            }
            if(birthyear.length() == 4 && count == 4){
                break;
            }else{
                System.out.println("Error! The birth year has to be 4 numbers long.");
            }
        }    
        while (true) {
            int count = 0;
            
            System.out.print("Enter your phone number: XXX-XXX-XXXX\n");
            String phonenumber = scan.nextLine();
            
            if (phonenumber.length() == 12 && phonenumber.charAt(3) == '-' && phonenumber.charAt(7) == '-') {
                for (int i = 0; i < phonenumber.length(); i++) {
                    if (i != 3 && i != 7) {
                        if (phonenumber.charAt(i) >= 48 && phonenumber.charAt(i) <= 57) {
                            count++;
                        }
                    }
                }
                
                if (count == 10) {
                    break;
                } else {
                    System.out.println("Error! Your phone number must contain only digits in the number positions.");
                }
            } else {
                System.out.println("Error! Your phone number must be inputted with the following format: XXX-XXX-XXXX");
            }
        }
        while (true) {
            System.out.print("Enter your email address: \n");
            String email = scan.nextLine();
            
            int atIndex = email.indexOf('@');
            int dotIndex = email.lastIndexOf('.');
            
            if (atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < email.length() - 1) {
                break;
            } else {
                System.out.println("Error! Invalid email format (must include '@' and a '.' domain).");
            }
        }
        System.out.print("Enter your username: \n");
        String username = scan.nextLine();

        // --- PASSWORD ---
        String savedPassword = "";
        while (true) {
            int digits = 0;
            int upper = 0;
            int lower = 0;
            
            System.out.print("Enter your password: \n");
            String password = scan.nextLine();
            
            for (int i = 0; i < password.length(); i++) {
                char c = password.charAt(i);
                if (c >= 48 && c <= 57) {
                    digits++;
                } else if (c >= 65 && c <= 90) {
                    upper++;
                } else if (c >= 97 && c <= 122) {
                    lower++;
                }
            }
            
            if (password.length() >= 8 && digits >= 2 && upper >= 1 && lower >= 1) {
                savedPassword = password; // saved so we can check it in verify & login
                break;
            } else {
                System.out.println("Error! Password must be at least 8 characters, contain at least 2 numbers, 1 lowercase and 1 uppercase letter.");
            }
        }
        while (true) {
            System.out.print("Re-enter your password: \n");
            String verifyPass = scan.nextLine();
            
            if (savedPassword.equals(verifyPass)) {
                break;
            } else {
                System.out.println("Error! Passwords do not match.");
            }
        }

        System.out.println("\n** You have successfully created your account! **\n");
        while (true) {
            System.out.print("Enter your username: \n");
            String loginUser = scan.nextLine();
            
            System.out.print("Enter your password: \n");
            String loginPass = scan.nextLine();
            
            if (loginUser.equals(username) && loginPass.equals(savedPassword)) {
                System.out.println("\n** You have successfully entered the system! **");
                break;
            } else {
                System.out.println("Error! Those credentials were not recognized.\n");
            }
        }

        scan.close();
    }
}