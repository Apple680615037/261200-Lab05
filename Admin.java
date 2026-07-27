import java.time.LocalDate;

public class Admin extends User {

    public Admin() {
        super();
    }

    public Admin(String name, int year, int month, int date) {
        super(name, year, month, date);
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " | User Type : admin";
    }


    public String getInfo(boolean full) {
        if (full) {
            return this.getInfo() + " | Today's Date : " + LocalDate.now();
        } else {
            return "Name : " + this.name + " , DOB : " + this.dob;
        }
    }

    public int getAge() {
        return LocalDate.now().getYear() - this.dob.getYear();
    }

    @Override
    public String getBirthdayGreeting() {
        String baseMessage = super.getBirthdayGreeting();
        if (this.isBirthday()) {
            return baseMessage + " You are " + this.getAge() + " years old!";
        }
        else {
            return baseMessage;
        }
    }
}