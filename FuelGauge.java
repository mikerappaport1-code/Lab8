/**
 * The FuelGauge class simulates a car's fuel gauge.
 *
 * @author Michael Rappaport
 */
public class FuelGauge
{
    public static final int MAX_FUEL = 15;
    private int fuelAmount;

    /**
     * Constructs a FuelGauge object.
     *
     * @param fuel the starting amount of fuel
     */
    public FuelGauge(int fuel)
    {
        if (fuel > MAX_FUEL)
        {
            fuelAmount = MAX_FUEL;
        }
        else if (fuel < 0)
        {
            fuelAmount = 0;
        }
        else
        {
            fuelAmount = fuel;
        }
    }

    /**
     * Copy constructor for FuelGauge.
     *
     * @param object2 the FuelGauge object to copy
     */
    public FuelGauge(FuelGauge object2)
    {
        fuelAmount = object2.fuelAmount;
    }

    /**
     * Gets the amount of fuel.
     *
     * @return the amount of fuel
     */
    public int getFuelAmount()
    {
        return fuelAmount;
    }

    /**
     * Adds one gallon of fuel if the tank is not full.
     */
    public void addFuel()
    {
        if (fuelAmount < MAX_FUEL)
        {
            fuelAmount++;
        }
    }

    /**
     * Removes one gallon of fuel if the tank is not empty.
     */
    public void burnFuel()
    {
        if (fuelAmount > 0)
        {
            fuelAmount--;
        }
    }

    /**
     * Fills the tank to the maximum fuel amount.
     */
    public void fillTank()
    {
        fuelAmount = MAX_FUEL;
    }
}
