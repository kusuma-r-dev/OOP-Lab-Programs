import java.util.Scanner;
public class LabProgram8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // Accept email address
        System.out.print("Enter your email address: ");
        String email = sc.nextLine();

        // 1. Find length
        System.out.println("Length of email: " + email.length());

        // 2. Extract username
        int pos = email.indexOf('@');

        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        // 3. Extract and compare domain
        String domain = email.substring(pos + 1);

        System.out.println("Domain: " + domain);

        if(domain.equals("bmsce.ac.in"))
            System.out.println("Institutional email");
        else
            System.out.println("Not an institutional email");

        // 4. Convert email to lowercase
        String lowerEmail = email.toLowerCase();
        System.out.println("Lowercase email: " + lowerEmail);

        // 5. Check prefix
        System.out.print("Enter the registration number/prefix: ");
        String prefix = sc.nextLine();

        if(email.startsWith(prefix))
            System.out.println("Email starts with the given prefix");
        else
            System.out.println("Email does not start with the given prefix");

        // 6. Check valid domain using endsWith()
        if(email.endsWith("bmsce.ac.in"))
            System.out.println("Email ends with the valid domain");
        else
            System.out.println("Email does not end with the valid domain");

        // 7. Replace domain
        String newEmail = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated email: " + newEmail);

        // 8. Check whether email contains a sequence
        System.out.print("Enter a character or sequence to search: ");
        String search = sc.nextLine();

        if(email.contains(search))
            System.out.println("Email contains the given sequence");
        else
            System.out.println("Email does not contain the given sequence");

        // 9. Remove leading and trailing spaces
        String trimmedEmail = email.trim();
        System.out.println("Trimmed email: " + trimmedEmail);

        // 10. Compare two email addresses ignoring case
        System.out.print("Enter another email address: ");
        String email2 = sc.nextLine();

        if(email.trim().equalsIgnoreCase(email2.trim()))
            System.out.println("Both email addresses are identical");
        else
            System.out.println("Email addresses are different");

        sc.close();
    }
}
