package student;

/**
 * Greyscale class is a transformation that converts an image to greyscale
 * by setting each pixel's RGB values to the average of its original RGB values.
 */
public class Greyscale extends Transformation{

    /**
     * Transforms the color of a specific pixel by converting it to a greyscale color.
     * The greyscale value is calculated as the average of the pixel's red, green, and blue values.
     * @param x the x-coordinate of the pixel in the image.
     * @param y the y-coordinate of the pixel in the image.
     * @param originalColor the original color of the pixel.
     * @param image RGBImage containing the pixel.
     * @return an RGBColor in greyscale.
     */
    @Override
    protected RGBColor do_transform(int x, int y, RGBColor originalColor, RGBImage image) {
        int greyValue = (originalColor.getBlue() + originalColor.getGreen() + originalColor.getRed()) / 3;
        return new RGBColor(greyValue, greyValue, greyValue);
    }
}