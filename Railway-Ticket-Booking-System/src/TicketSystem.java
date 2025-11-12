import java.util.*;

public class TicketSystem {


    private List<String> AvailableBerths = new ArrayList<>(Arrays.asList("L","u","m"));

    private Queue<Passenger> racQueue = new LinkedList<>();
    private Queue<Passenger> WaitingQueue = new LinkedList<>();

    private List<Passenger> comfirmedPassengers = new ArrayList<>();

    private  int TicketCounter = 1 ;

    public void ticketbooking(String name , int age , String gender ,String berthpreference){
        String TicketId = "T"+TicketCounter++;
        Passenger passenger;
        if(!AvailableBerths.isEmpty()){
            String AllocatedBerth = allocateberth(age,gender,berthpreference );
            passenger = new Passenger(name,age,berthpreference,AllocatedBerth,TicketId,gender);
            comfirmedPassengers.add(passenger);
            AvailableBerths.remove(AllocatedBerth);
            System.out.println("Ticket Booked successsfully " + passenger);
        } else if (racQueue.size()<1) {

            passenger = new Passenger(name,age,berthpreference,"RAC",TicketId,gender);
            racQueue.offer(passenger);
            System.out.println("Ticket in RAC "+passenger);
        } else if (WaitingQueue.size()<1) {
            passenger = new Passenger(name,age,berthpreference,"Waiting List",TicketId,gender);
            WaitingQueue.offer(passenger);
            System.out.println("Ticket is Waiting list "+ passenger);
        }
        else{
            System.out.println("No Tickets Available");
        }

    }
    public String allocateberth(int age , String  gender , String preference){
        if(age>60||gender.equals("female")&&AvailableBerths.contains("l")){
            return "l";
        } else if (AvailableBerths.contains(preference)) {
            return preference;
        }
        else {
            return AvailableBerths.get(0);
        }
    }
    public void cancelTicket(String TicketId){
        Optional<Passenger> passengerOp = comfirmedPassengers.stream().filter(p->p.TicketId.equals(TicketId)).findFirst();


        if(passengerOp.isPresent()){
            Passenger passenger = passengerOp.get();
            comfirmedPassengers.remove(passenger);
            AvailableBerths.add(passenger.allocatedberth);
            if(!racQueue.isEmpty()){
                Passenger racpassenger = racQueue.poll();
                String AllocatedBerth = allocateberth(racpassenger.age,racpassenger.gender,racpassenger.berthPreference);
                racpassenger.allocatedberth=AllocatedBerth;
                comfirmedPassengers.add(racpassenger);
                AvailableBerths.remove(AllocatedBerth);
                System.out.println("RAC Ticket to Comfirmed "+racpassenger);
            }
            if(!WaitingQueue.isEmpty()){
                Passenger waitingPassenger = WaitingQueue.poll();
                waitingPassenger.allocatedberth="RAC";
                racQueue.offer(waitingPassenger);
                System.out.println("Waiting Ticket to RAC ");


            }
        }
        else{
            System.out.println("no Ticket found with "+ TicketId);
        }

    }
    public void printBookedTickets(){
        if(comfirmedPassengers.isEmpty()){
            System.out.println("No Comfirmed tickets");
        }
        else{
            System.out.println("Comfirmed tickets  ");
            for(Passenger passenger : comfirmedPassengers){
                System.out.println(passenger);
            }
        }
    }

    public  void AvailableTickets(){
        System.out.println("Available Berths "+ AvailableBerths.size());
        System.out.println("Available RAC Tickets "+racQueue.size());
        System.out.println("Available Waiting Tickets "+WaitingQueue.size());
    }

    public void viewRACTickets(){
        if(racQueue.isEmpty()){
            System.out.println("No tickets");
        }
        else {
            System.out.println("RAC Tickets ");
            for (Passenger passenger : racQueue){
                System.out.println(passenger);
            }
        }
    }

    public void viewWAitingTickets(){
        if(WaitingQueue.isEmpty()){
            System.out.println("No tickets");
        }
        else {
            System.out.println("Waiting Tickets ");
            for (Passenger passenger : WaitingQueue){
                System.out.println(passenger);
            }
        }
    }



}
