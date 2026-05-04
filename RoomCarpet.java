/**
 * Represents the size of a rectangular room.
 *
 * @author Michael Rappaport
 */
public class RoomCarpet
{
    private String name;
    private double length;
    private double width;

    /**
     * Constructs a RoomCarpet object.
     *
     * @param inName the name of the room
     * @param inLen the length of the room
     * @param inWidth the width of the room
     */
    public RoomCarpet(String inName, double inLen, double inWidth)
    {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /**
     * Copy constructor for RoomCarpet.
     *
     * @param object2 the RoomCarpet object to copy
     */
    public RoomCarpet(RoomCarpet object2)
    {
        name = object2.name;
        length = object2.length;
        width = object2.width;
    }

    /**
     * Calculates the area of the room.
     *
     * @return the area of the room
     */
    public double getArea()
    {
        return length * width;
    }

    /**
     * Returns the room information as a String.
     *
     * @return room name, length, width, and area
     */
    public String toString()
    {
        return "Room Name: " + name +
               "\nLength: " + length +
               "\nWidth: " + width +
               "\nArea: " + String.format("%,.2f", getArea());
    }
}
