class StepCounter {
    static int totalStepsAllUsers = 0;
    private int individualSteps = 0;
    public void walk(int steps) {
        if (steps > 0) {
            individualSteps += steps;
            totalStepsAllUsers += steps;
        }
    }
    public int getIndividualSteps() {
        return individualSteps;
    }
    public static int getTotalStepsAllUsers() {
        return totalStepsAllUsers;
    }
    public static void resetGlobalSteps() {
        totalStepsAllUsers = 0;
    }
}

