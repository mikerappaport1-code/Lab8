/**
 * The Odometer class simulates a car's odometer.
 *
 * @author Michael Rappaport
 */
public class Odometer
{
    public static final int MAX_MILEAGE = 999999;
    public static final int MPG = 24;

    private FuelGauge gauge;
    private int mileage;
    private int milesSinceAddingFuel;

    /**
     * Constructs an Odometer object.
     *
     * @param fuelGauge the FuelGauge object
     * @param miles the starting mileage
     */
    public Odometer(FuelGauge fuelGauge, int miles)
    {
        gauge = new FuelGauge(fuelGauge);

        if (miles > MAX_MILEAGE)
        {
            mileage = 0;
        }
        else if (miles < 0)
        {
            mileage = 0;
        }
        else
        {
            mileage = miles;
        }

        milesSinceAddingFuel = 0;
    }

    /**
     * Drives the car one mile.
     */
    public void drive()
    {
        if (gauge.getFuelAmount() > 0)
        {
            if (mileage == MAX_MILEAGE)
            {
                mileage = 0;
            }
            else
            {
                mileage++;
            }

            milesSinceAddingFuel++;

            if (milesSinceAddingFuel % MPG == 0)
            {
                gauge.burnFuel();
            }
        }
    }

    /**
     * Gets the current mileage.
     *
     * @return the current mileage
     */
    public int getMileage()
    {
        return mileage;
    }

    /**
     * Gets the amount of fuel left.
     *
     * @return the amount of fuel left
     */
    public int getFuelAmount()
    {
        return gauge.getFuelAmount();
    }

    /**
     * Returns the mileage and fuel information.
     *
     * @return mileage and fuel left
     */
    public String toString()
    {
        return String.format("Mileage: %6d, Fuel(Gal Left): %2d",
                             mileage, gauge.getFuelAmount());
    }
}
