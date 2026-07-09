package com.stopwatch.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;

public class ColorUtils {

    private ColorUtils() {
    }

    public static Color getElementPixel(WebElement element, double xRatio, double yRatio) {
        try {
            byte[] png = element.getScreenshotAs(OutputType.BYTES);
            BufferedImage img = ImageIO.read(new ByteArrayInputStream(png));
            int x = (int) (img.getWidth() * xRatio);
            int y = (int) (img.getHeight() * yRatio);
            return new Color(img.getRGB(x, y));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read element screenshot", e);
        }
    }
}
