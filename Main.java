void main(){

    int currentMonth = LocalDate.now().getMonthValue();
    int currentDay = LocalDate.now().getDayOfMonth();

    User user1 = new User("Sylvester", 1946, 7, 6);
    System.out.println(user1.name);
    System.out.println(user1.getInfo());
    Admin nicolas = new Admin("Nicolas",1946, 7, 6);

    System.out.println(nicolas.getInfo());
    System.out.println(nicolas.getInfo(true));
    System.out.println(nicolas.getInfo(false));

    User user2 = new User("Nemo", 1946, currentMonth, currentDay);
    Admin Admin1 = new Admin("dory",1964, currentMonth, currentDay);

    System.out.println(user2.name);
    System.out.println(user2.getInfo());
    System.out.println(Admin1.getInfo());
    System.out.println(Admin1.getInfo(true));
    System.out.println(Admin1.getInfo(false));
    System.out.println(user2.getBirthdayGreeting());
    System.out.println(Admin1.getBirthdayGreeting());
}