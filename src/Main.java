//import java.util.Scanner;
//public class Main {
//      public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        Sensor[] sensors = new Sensor[5];
//        double total = 0;
//        for (int i = 0; i < sensors.length; i++) {
//            System.out.println("Enter location for sensor " + (i + 1) + ":");
//            String location = input.nextLine();
//            System.out.println("Enter temperature reading:");
//            double reading = input.nextDouble();
//            input.nextLine();
//            sensors[i] = new Sensor(location, reading);
//            total += sensors[i].getReading();
//        }
//        double average = total / sensors.length;
//        System.out.println("Average Temperature: " + average);
//    }
//}

//public class Main {
//    public static void main(String[] args) {
//        StepCounter userA = new StepCounter();
//        StepCounter userB = new StepCounter();
//        userA.walk(1000);
//        userB.walk(2000);
//        userA.walk(500);
//        System.out.println("User A steps: " + userA.getIndividualSteps());
//        System.out.println("User B steps: " + userB.getIndividualSteps());
//        System.out.println("Total steps (all users): " + StepCounter.getTotalStepsAllUsers());
//        StepCounter.resetGlobalSteps();
//        System.out.println("After reset:");
//        System.out.println("Total steps (all users): " + StepCounter.getTotalStepsAllUsers());
//    }
//}

//public class Main {
//    public static void main(String[] args) {
//        StopWatch input = new StopWatch();
//        input.start();
//        for (int i = 0; i < 1_000_000; i++) {
//            MathTool.factorialRecursive(20);
//        }
//        input.stop();
//        long recursiveTime = input.getElapsedTime();
//        input.start();
//        for (int i = 0; i < 1_000_000; i++) {
//            MathTool.factorialIterative(20);
//        }
//        input.stop();
//        long iterativeTime = input.getElapsedTime();
//        System.out.println("Recursive time(ms): " + recursiveTime);
//        System.out.println("Iterative time(ms): " + iterativeTime);
//    }
//}