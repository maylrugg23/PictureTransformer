package student;

/**
 * The AddBorder class is a transformation that adds a border of a specified width and color
 * around an image. The border color is applied to the outermost pixels defined by the width,
 * while the inner region of the image remains unchanged.
 */
public class AddBorder extends Transformation{

    /**
     * The width of the border in pixels.
     */
    private int width;

    /**
     * The color of the border as an RGBColor object.
     */
    private RGBColor borderColor;

    /**
     * Constructs an AddBorder transformation with the border width and color.
     * @param width is width of the border in pixels.
     * @param borderColor is the color of the border as an RGBColor object.
     */
    public AddBorder(int width, RGBColor borderColor) {
        this.width = width;
        this.borderColor = borderColor;
    }

    /**
     * Transforms the color of a specific pixel based on its position. If said pixel is within
     * the border area, it is set to the border color. Else, the original color is retained.
     * @param x the x-coordinate of the pixel in the image.
     * @param y the y-coordinate of the pixel in the image.
     * @param originalColor the original color of the pixel.
     * @param image the RGBImage containing the pixel.
     * @return the transformed RGBColor, either border color for edge pixels or original color for inner pixels.
     */
    @Override
    protected RGBColor do_transform(int x, int y, RGBColor originalColor, RGBImage image) {
        int imageWidth = image.getWidth();
        int imageHeight = image.getHeight();

        boolean isEdge = false;

        if (x <= width - 1 || x >= imageWidth - width) {
            isEdge = true;
        } else if (y <= width - 1 || y >= imageHeight - width) {
            isEdge = true;
        }

        if (isEdge) {
            return borderColor;
        } else {
            return originalColor;
        }
    }
}


   /*for (int i = 0; i < imageWidth; i++) {
        if (i == 0 + width || i == imageHeight - width) {

        }
        for (int j = 0; j < imageHeight; j++) {

        }
        }
*/