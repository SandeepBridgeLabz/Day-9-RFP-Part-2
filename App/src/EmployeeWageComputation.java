class EmployeeWageComputation {

    public static final int IS_PART_TIME = 1;
    public static final int IS_FULL_TIME = 2;

    public static int computeEmpWage(String company,
                                     int empRatePerHour,
                                     int numOfWorkingDays,
                                     int maxHrsInMonth) {

        int totalEmpHrs = 0;
        int totalWorkingDays = 0;

        while (totalEmpHrs <= maxHrsInMonth &&
                totalWorkingDays < numOfWorkingDays) {

            totalWorkingDays++;

            int empHrs = 0;

            int empCheck = (int) Math.floor(Math.random() * 10) % 3;

            switch (empCheck) {
                case IS_PART_TIME:
                    empHrs = 4;
                    break;

                case IS_FULL_TIME:
                    empHrs = 8;
                    break;

                default:
                    empHrs = 0;
            }

            totalEmpHrs += empHrs;
        }

        int totalEmpWage = totalEmpHrs * empRatePerHour;

        System.out.println("Company : " + company);
        System.out.println("Total Employee Wage : " + totalEmpWage);

        return totalEmpWage;
    }

    public static void main(String[] args) {

        computeEmpWage("TCS", 20, 20, 100);
        computeEmpWage("Infosys", 25, 22, 120);
    }
}