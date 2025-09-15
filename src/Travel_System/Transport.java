package Travel_System;



    abstract class Transport{
        abstract double ticketFare(int distance); //abstract method
        String transportName;
        Transport(String transportName){
            this.transportName=transportName;
        }

        void displayTransport(){
            System.out.println("Transport Selected:"+this.transportName);
        }

        static class Metro extends Travel_System.Transport {     //inheritance

            Metro(){
                super("metro");
            }
            //override the abstract method in child class using concept is polymorphism
            double ticketFare(int distance){
                double amount =distance*10;
                return amount;
            }
        }

        static class Train extends Travel_System.Transport {
            Train(){
                super("train");
            }

            double ticketFare(int distance){
                double amount =distance * 5;
                return amount;
            }
        }

        static class Bus extends Travel_System.Transport {
            Bus(){
                super("bus");
            }

            double ticketFare(int distance){
                double amount =distance * 8;
                return amount;
            }
        }
    }

