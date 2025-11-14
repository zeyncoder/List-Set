package UniquePhoneNumbers;

import java.util.HashSet;

import java.util.HashSet;
import java.util.Scanner;

public class UniquePhoneNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashSet<String> phoneNumbers = new HashSet<>();

        System.out.print("Neçə ədəd telefon nömrəsi daxil etmək istəyirsiniz? ");
        int count = sc.nextInt();
        sc.nextLine();


        for (int i = 0; i < count; i++) {
            System.out.print((i + 1) + ". nömrəni daxil edin: ");
            String number = sc.nextLine();
            phoneNumbers.add(number);
        }

        System.out.println("  telefon nömrələri: " + phoneNumbers);
        System.out.println("  nömrə sayı: " + phoneNumbers.size());


        System.out.print("Yoxlamaq istədiyiniz nömrəni daxil edin: ");
        String checkNumber = sc.nextLine();

        if (phoneNumbers.contains(checkNumber)) {
            System.out.println(" Bu nömrə artıq istifadə olunur: " + checkNumber);
        } else {
            System.out.println(" Bu nömrə istifadə olunmur: " + checkNumber);
            System.out.println(" Nömrə əlavə olunur...");
            phoneNumbers.add(checkNumber);
            System.out.println("Nömrə" + checkNumber + " əlavə olundu");
        }

        System.out.println(" Son siyahı: " + phoneNumbers);

        sc.close();
    }
}

