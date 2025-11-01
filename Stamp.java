package student;

/**
 * The Stamp class is a transformation that overlays a smaller image onto a larger image.
 * If a pixel in the main image falls within the bounds of the stamp image, the color of that pixel
 * is averaged with the corresponding pixel color in the stamp image.
 */
public class Stamp extends Transformation {

    /**
     * The RGBImage to overlay onto the main image as a stamp.
     */
    private RGBImage toStamp;

    /**
     * Constructs a Stamp transformation with the specified image to be used as a stamp.
     * @param toStamp smaller RGBImage to overlay onto the main image.
     */
    public Stamp(RGBImage toStamp) {
        this.toStamp = toStamp;
    }

    /**
     * Transforms the color of a specific pixel by overlaying it with the corresponding color
     * from the stamp image, if the pixel is within the bounds of the stamp. The final color
     * is the average of the original and stamp colors.
     * @param x the x-coordinate of the pixel in the main image.
     * @param y the y-coordinate of the pixel in the main image.
     * @param originalColor the original color of the pixel in the main image.
     * @param image RGBImage containing the pixel.
     * @return the new RGBColor that is an average of the original color and the stamp color,
     * or original color otherwise.
     */
    @Override
    protected RGBColor do_transform(int x, int y, RGBColor originalColor, RGBImage image) {
        boolean inRange = false;
        int stampWidth = toStamp.getWidth();
        int stampHeight = toStamp.getHeight();

        // Check if the pixel is within the bounds of the stamp
        if (x < stampWidth && y < stampHeight) {
            inRange = true;
            RGBColor stampColor = toStamp.getColor(x,y);

            // Calculate the average color between the original and the stamp color
            int newRed = (originalColor.getRed() + stampColor.getRed()) / 2;
            int newGreen = (originalColor.getGreen() + stampColor.getGreen()) / 2;
            int newBlue = (originalColor.getBlue() + stampColor.getBlue()) / 2;

            return new RGBColor(newRed, newGreen, newBlue);
        } else {
            return originalColor;
        }
    }
}
