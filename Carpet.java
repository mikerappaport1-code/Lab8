/**
 * Calculates the cost of carpeting a room.
 *
 * @author Michael Rappaport
 */
public class Carpet
{
    private RoomCarpet size;
    private double costPerSqFt;

    /**
     * Constructs a Carpet object.
     *
     * @param area the RoomCarpet object
     * @param cost the cost per square foot
     */
    public Carpet(RoomCarpet area, double cost)
    {
        size = new RoomCarpet(area);
        costPerSqFt = cost;
    }

    /**
     * Calculates the total cost of the carpet.
     *
     * @return the total carpet cost
     */
    public double getCost()
    {
        return size.getArea() * costPerSqFt;
    }

    /**
     * Returns the carpet information as a String.
     *
     * @return room information, cost per square foot, and total cost
     */
    public String toString()
    {
        return size +
               "\nThe cost per sq ft is: " + String.format("$%,.2f", costPerSqFt) +
               "\nThe total cost is: " + String.format("$%,.2f", getCost());
    }
}
