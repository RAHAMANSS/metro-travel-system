
package Travel_System;
 public class Passenger{

        //Encapsulation using private key
        private String name; //using private key word only access the inside the class only
        private int age;
        private int ticketId;

        static int ticketCount =100; // can't change the ticket counter so using static key word
        Passenger(String name,int age){
            this.name=name;
            this.age=age;
            this.ticketId=++ticketCount;
        }

        // Encapsulation->(getter) allow the control access private
        String getName() {return this.name;}
        int getAge() {return this.age;}
        int getTicketId(){ return this.ticketId;}

    }

