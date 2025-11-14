package RewardPointsSystem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class RewardPointsSystem {
        public static void main(String[] args) {

            ArrayList<String> purchases = new ArrayList<>();
            purchases.add("Aysel");
            purchases.add("Rauf");
            purchases.add("Aysel");
            purchases.add("Kamal");
            purchases.add("Aysel");

            System.out.println("Bütün alışlar: " + purchases);


            HashSet<String> uniqueCustomers = new HashSet<>(purchases);

            System.out.println("Unikal müştərilər: " + uniqueCustomers);
            System.out.println("Unikal müştəri sayı: " + uniqueCustomers.size());

            ArrayList<String>sortedList = new ArrayList<>();
            sortedList.addAll(uniqueCustomers);
//            ArrayList<String> sortedList = new ArrayList<>(uniqueCustomers);
           Collections.sort(sortedList);

            System.out.println("Sıralanmış müştərilər: " + sortedList);
        }
    }

