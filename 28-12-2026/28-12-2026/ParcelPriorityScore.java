public class ParcelPriorityScore {
    public static void main(String[] args) {
        boolean isFragile = true;
        boolean isPerishable = false;
        boolean isExpress = true;
        int distanceKm = 250;

        int priorityScore = 0;

        if (isFragile) {
            priorityScore = priorityScore + 30;
        }
        if (isPerishable) {
            priorityScore = priorityScore + 35;
        }
        if (isExpress) {
            priorityScore = priorityScore + 40;
        }
        if (distanceKm >= 200) {
            priorityScore = priorityScore + 20;
        } else if (distanceKm >= 100) {
            priorityScore = priorityScore + 10;
        }

        String tier;
        if (priorityScore >= 80) {
            tier = "Tier-1 Urgent";
        } else if (priorityScore >= 50) {
            tier = "Tier-2 High";
        } else if (priorityScore >= 25) {
            tier = "Tier-3 Standard";
        } else {
            tier = "Tier-4 Economy";
        }

        System.out.println("Fragile: " + (isFragile ? "Yes" : "No"));
        System.out.println("Perishable: " + (isPerishable ? "Yes" : "No"));
        System.out.println("Express: " + (isExpress ? "Yes" : "No"));
        System.out.println("Distance: " + distanceKm + " km");
        System.out.println("Priority Score: " + priorityScore);
        System.out.println("Tier: " + tier);
    }
}
