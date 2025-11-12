//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutte
class Passenger {
    String name ;
    int age ;
    String gender;
    String berthPreference ;
    String allocatedberth ;
    String TicketId ;

    Passenger(String name, int age, String berthPreference, String allocatedberth , String TicketId , String gender){
        this.name=name;
        this.age=age;
        this.gender=gender;
        this.berthPreference=berthPreference;
        this.TicketId=TicketId;
        this.allocatedberth=allocatedberth;
    }
    @Override
    public String toString(){
        return "TicketId : "+TicketId+" Name : "+name+" Age : "+age+" Gender :"+gender+" Berth :" +allocatedberth;
    }
}