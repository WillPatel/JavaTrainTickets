import java.util.HashMap;

public class TicketCalculator {
    private static int getTimeSurcharge(String time) {
        // assume time format HH:MM
        String hourString = time.replace(":", "");
        int hour = Integer.parseInt(hourString);
        if (hour >= 700 && hour <= 900) return 20;
        if (hour >= 1700 && hour <= 1900) return 20;
        return 0;
    }

    public static int calculate(String destination, String departureLocation, String train, String time) {
        // Train base prices
        HashMap<String, Integer> trainPrice = new HashMap<String, Integer>();
        trainPrice.put("advance empire state express", 50);
        trainPrice.put("american express", 70);
        trainPrice.put("boston express", 30);

        // Distance prices between destinations
        HashMap<String, Integer> distancePrice = new HashMap<String, Integer>();
        // Ints are miles between cities
        distancePrice.put("oshkosh-madison", 90);
        distancePrice.put("madison-oshkosh", 90);

        distancePrice.put("oshkosh-stevens point", 65);
        distancePrice.put("stevens point-oshkosh", 65);

        distancePrice.put("madison-stevens point", 110);
        distancePrice.put("stevens point-madison", 110);

        int timeSurcharge = getTimeSurcharge(time);
        String BothCities = (departureLocation + "-" + destination).toLowerCase();
        int distanceSurcharge = distancePrice.get(BothCities);
        int trainSurcharge = trainPrice.get(train);

        return (timeSurcharge + distanceSurcharge + trainSurcharge);
    }

}
