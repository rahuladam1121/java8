package Stream;

public sealed class Vehicle permits Car, Bike {

        public void start(){

            System.out.println("Vehicle is starting");
        }
}
