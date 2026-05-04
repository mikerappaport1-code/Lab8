/**
 * Demonstrates the FuelGauge and Odometer classes.
 *
 * @author Michael Rappaport
 */
public class OdometerDemo
{
    public static void main(String[] args)
    {
        FuelGauge car1Fuel = new FuelGauge(6);

        System.out.println("Car1 gas level: " + car1Fuel.getFuelAmount());
        System.out.println("Car1 is filling up");
        car1Fuel.fillTank();
        System.out.println("Car1 gas level: " + car1Fuel.getFuelAmount());
        System.out.println("Car1 is off");
        System.out.println("------------------");

        Odometer car1 = new Odometer(car1Fuel, 1000);

        while (car1.getFuelAmount() > 0)
        {
            car1.drive();
            System.out.println(car1);
        }

        System.out.println("Out of gas!");

        FuelGauge car2Fuel = new FuelGauge(8);

        System.out.println("Car2 gas level: " + car2Fuel.getFuelAmount());
        System.out.println("Car2 is filling up");
        car2Fuel.fillTank();
        System.out.println("Car2 gas level: " + car2Fuel.getFuelAmount());
        System.out.println("Car2 is off");
        System.out.println("------------------");

        Odometer car2 = new Odometer(car2Fuel, 999850);

        while (car2.getFuelAmount() > 0)
        {
            car2.drive();
            System.out.println(car2);
        }

        System.out.println("Out of gas!");
    }
}
