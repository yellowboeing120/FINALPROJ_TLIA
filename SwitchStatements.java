public class SwitchStatements {
    public static void main(String[] args) {
        System.out.println("=== Switch Statements ===");

        // Traditional switch with int
        int day = 3;
        System.out.println("Day " + day + " is: ");
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid day");
        }

        // Switch with String
        String fruit = "Apple";
        System.out.println("\\nFruit: " + fruit);
        switch (fruit) {
            case "Apple":
                System.out.println("Red or green");
                break;
            case "Banana":
                System.out.println("Yellow");
                break;
            case "Orange":
                System.out.println("Orange color");
                break;
            default:
                System.out.println("Unknown fruit");
        }

        // Switch with enum
        enum Season { SPRING, SUMMER, FALL, WINTER }
        Season current = Season.SUMMER;
        System.out.println("\\nSeason: " + current);
        switch (current) {
            case SPRING:
                System.out.println("Flowers bloom");
                break;
            case SUMMER:
                System.out.println("Hot weather");
                break;
            case FALL:
                System.out.println("Leaves fall");
                break;
            case WINTER:
                System.out.println("Cold weather");
                break;
        }

        // Switch expression (Java 14+)
        int month = 4;
        String quarter = switch (month) {
            case 1, 2, 3 -> "Q1";
            case 4, 5, 6 -> "Q2";
            case 7, 8, 9 -> "Q3";
            case 10, 11, 12 -> "Q4";
            default -> "Invalid";
        };
        System.out.println("\\nMonth " + month + " is in " + quarter);
    }
}
