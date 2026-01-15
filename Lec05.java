void main() {
    LocalDate day = LocalDate.now();
    int currentMonth = day.getMonthValue();
    int currentDay = day.getDayOfMonth();
    User john = new User("John", 1954, currentMonth, currentDay);
    john.displayInfo();
    System.out.print("Testing Birthday Wish: ");
    john.displayHappyBirthday();
    System.out.println("---------------------------");
    Admin nicolas = new Admin("Nicolas", 1964, currentMonth, currentDay);
    nicolas.displayInfo();
    System.out.print("Testing Birthday Wish: ");
    nicolas.displayHappyBirthday();
    System.out.println("---------------------------");
    }
