import zero.Color;
import zero.GameApp;
import zero.Key;

public class Main extends GameApp{
    private int targetSize = 36;
    private int hits;
    private int misses;

    public void settings(){
        size(320, 235);
    }

    public void update(double seconds){
        if(keyPressed(Key.R)){
            hits = 0;
            misses = 0;
        }else if(mousePressed() && hits < 5 && misses < 3){
            checkClick(mouseX(), mouseY());
        }
    }

    private void checkClick(double x, double y){
        if(x >= targetX() && x < targetX() + targetSize && y >= targetY() && y < targetY() + targetSize){
            hits++;
        }else{
            misses++;
        }
    }

    private int targetX(){
        return 42 + hits * 50;
    }

    private int targetY(){
        return 89 + (hits % 2) * 62;
    }

    public void draw(){
        background(Color.BLUE);
        fill(Color.WHITE);
        textSize(24);
        textCentered("Five Sparks", 160, 31);
        textSize(15);
        textCentered("Hits: " + hits + "/5     Misses: " + misses + "/3", 160, 59);

        if(hits == 5){
            textCentered("You win. 'R' to restart.", 160, 129);
        }else if(misses == 3){
            textCentered("Out of tries. 'R' to restart.", 160, 129);
        }else{
            fill(Color.GOLD);
            rect(targetX(), targetY(), targetSize, targetSize);
            fill(Color.WHITE);
            textCentered("Click the gold square. 'R' to restart.", 160, 216);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}