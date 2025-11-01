package student;

/**
 * The ColorPallet class is a transformation that replaces each pixel's color in an image
 * with the closest matching color from an already defined color palette.
 */
public class ColorPallet extends Transformation {

    /**
     * An array of RGBColor objects that represent the color palette to match each pixel against.
     */
    private RGBColor[] pallet;

    /**
     * Constructs a ColorPallet transformation with the specified color palette.
     * @param pallet is an array of RGBColor objects to use for color matching.
     */
    public ColorPallet(RGBColor[] pallet) {
        this.pallet = pallet;
    }

    /**
     * Transforms the color of a specific pixel by finding the closest matching color in the
     * provided palette in RGB color space.
     * @param x the x-coordinate of the pixel in the image.
     * @param y the y-coordinate of the pixel in the image.
     * @param originalColor the original color of the pixel.
     * @param image RGBImage containing the pixel.
     * @return the RGBColor from the palette that is closest to the original color.
     */
    @Override
    protected RGBColor do_transform(int x, int y, RGBColor originalColor, RGBImage image) {
        double isClosest = 1000;
        RGBColor colorReplace = null;

        // Iterate over the palette to find the color with the smallest distance to the original color
        for (int i = 0; i < pallet.length; i++) {
            if (originalColor.distance(originalColor, pallet[i]) < isClosest) {
                isClosest = originalColor.distance(originalColor, pallet[i]);
                colorReplace = pallet[i];
            }
        }
        return colorReplace;
    }
}