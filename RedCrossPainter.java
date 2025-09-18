import org.code.neighborhood.*;

public class RedCrossPainter extends PainterPlus {

  public void paintCross(String color) {
    moveFour();
    turnRight();
    paintVerticalRow(color);
    cornerTurn();
    paintHorizantalRow(color);
  }

  public void paintRow(String color) {
    while (canMove()) {
      paint(color);
      move();
    }
    paint(color);
  }

  public void turnToNorth() {
    if (isFacingSouth()) {
      turnLeft();
      
      if (canMove()){
        move();
      }
      
      turnLeft();
    }
  }

  public void turnToSouth() {
    if (isFacingNorth()) {
      turnRight();
      
      if (canMove()){
        move();
      }
      
      turnRight();
    }
  }

  public void turnToEast() {
    if (isFacingWest()) {
      turnLeft();
      
      if (canMove()){
        move();
      }
      
      turnLeft();
    }
  }

  public void turnToWest() {
    if (isFacingEast()) {
      turnRight();
      
      if (canMove()){
        move();
      }
      
      turnRight();
    }
  }

  public void paintVerticalRow(String color) {
    paintRow(color);
    turnToNorth();
    paintRow(color);
    turnToSouth();
    paintRow(color);
    turnToNorth();
    paintRow(color);
  }
  
  public void paintHorizantalRow(String color) {
    paintRow(color);
    turnToWest();
    paintRow(color);
    turnToEast();
    paintRow(color);
    turnToWest();
    paintRow(color);
    turnToEast();
  }

  public void cornerTurn() {
    turnLeft();
    moveFour();
    moveThree();
    turnLeft();
    moveFour();
    turnLeft();
  }
  
  public void moveFour() {
    move();
    move();
    move();
    move();
  }

  public void moveThree() {
    move();
    move();
    move();
  }
}