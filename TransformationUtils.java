package student;

/**
 * The TransformationUtils class provides utility methods for applying multiple transformations
 * to an image in sequence.
 */
public class TransformationUtils {

    /**
     * Applies a series of transformations to an image file and saves the transformed image
     * to an output file.
     * @param transformations array of Transformation objects to be applied to the image.
     * @param inputFile the path to the input image file.
     * @param outputFile the path to the output image file where the transformed image will be saved.
     */
    public static void transformMany(Transformation[] transformations,
                                     String inputfle, String otpFile) {
        // Load the image from the specified input file
        RGBImage image = RGBImageUtil.load(inputFile);

        // Apply each transformation in the array sequentially
        for (Transformation t : transformations) {
            image = t.transform(image);
        }
        
        // Save the transformed image to the specified output file
        RGBImageUtil.saveImage(image, outputFile);
    }
}
