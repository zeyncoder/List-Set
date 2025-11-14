package CityTravelTracker;

import java.util.LinkedHashSet;

public class CityTravelTracker {
    public static void main(String[] args) {
        LinkedHashSet<String> travelRoute = new LinkedHashSet<>();


                travelRoute.add("Baku");
                travelRoute.add("Ganja");
                travelRoute.add("Tbilisi");
                travelRoute.add("Istanbul");


                travelRoute.add("Ganja");
                travelRoute.add("Baku");

                System.out.println(" İlkin səfər marşrutu: " + travelRoute);


                travelRoute.add("Ankara");
                travelRoute.add("Berlin");

                System.out.println("Yeni şəhərlər əlavə olundu");
                System.out.println("Son səyahət marşrutu: " + travelRoute);
            }
        }


