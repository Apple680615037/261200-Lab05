import java.time.LocalDate;

public class User {
    protected  String name;
    protected  LocalDate dob;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(int year,int month,int date) {
        LocalDate dob = LocalDate.of(year,month,date);
        if(dob.isAfter(LocalDate.now())){
            this.dob = LocalDate.now();
        }else{
            this.dob = LocalDate.of(year,month,date);
        }
    }

    public User(){
        this("Unknown",LocalDate.now().getYear(), LocalDate.now().getMonthValue(), LocalDate.now().getDayOfMonth());
    }

    public User (String name,int year,int month,int date){
        this.setName(name);
        this.setDob(year,month,date);
    }

    public String getInfo(){
        return "Name : "+ this.name + " , DOB :" + this.dob;
    }

    public  boolean isBirthday(){
        LocalDate today = LocalDate.now();
        return this.dob.getMonthValue() == today.getMonthValue() &&
                this.dob.getDayOfMonth() == today.getDayOfMonth();
    }

    public String getBirthdayGreeting(){
        if(this.isBirthday()){
            return "HAPPY BIRTHDAY " + this.name + "!";
        } else{
            return "It's " + this.name + "'s birthday today.";
        }
    }
}