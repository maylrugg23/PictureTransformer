package student;

/**
 * The Brighten class is a transformation that increases the brightness of an image
 * by adjusting the RGB color values of each pixel by a specified amount.
 */
public class Brighten extends Transformation{

    /**
     * The amount by which increases the brightness of each color component (red, green, and blue).
     */
    private int amount;

    /**
     * Constructs a Brighten transformation with the specified brightness adjustment amount.
     * @param amount to add to each color component to brighten the image.
     */
    public Brighten(int amount) {
        this.amount = amount;
    }

    /**
     * Transforms the color of a specific pixel by increasing its red, green, and blue values
     * by the specified amount. This results in a brighter color for the pixel.
     * @param x the x-coordinate of the pixel in the image.
     * @param y the y-coordinate of the pixel in the image.
     * @param originalColor the original color of the pixel.
     * @param image RGBImage containing the pixel.
     * @return the new RGBColor with adjusted brightness.
     */
    @Override
    protected RGBColor do_transform(int x, int y, RGBColor originalColor, RGBImage image) {
        int newRed = originalColor.getRed() + amount;
        int newBlue = originalColor.getBlue() + amount;
        int newGreen = originalColor.getGreen() + amount;

        return new RGBColor(newRed, newGreen, newBlue);
    }
}
