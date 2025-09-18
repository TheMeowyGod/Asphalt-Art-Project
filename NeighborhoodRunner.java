import org.code.neighborhood.*;

public class NeighborhoodRunner {
  public static void main(String[] args) {

    BackgroundPainter Joe = new BackgroundPainter();
      Joe.setPaint(1000);
      Joe.paintBackground("white");

    RedCrossPainter Jay = new RedCrossPainter();
    Jay.setPaint(1000);
    Jay.paintCross("FireBrick");
  }
}