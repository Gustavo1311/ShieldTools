import shield.*;

public class Main extends App {
    double x = 50, y = 20, speedX = 1.5, speedY = 0;
    double bar = 50;
    int score = 0;

    protected void start() {
        every(30, this::move);  // about 33 times per second
    }

    void move() {
        speedY += 0.15;
        x += speedX;
        y += speedY;
        if (x < 4 || x > 96) speedX = -speedX;
        if (y > 120 && speedY > 0 && Math.abs(x - bar) < 16) {
            speedY = -5.5;
            score++;
        }
        if (y > 140) {
            message("Score: " + score);
            x = 50;
            y = 20;
            speedY = 0;
            score = 0;
        }
    }

    protected void draw(Screen s) throws Exception {
        s.canvas(100, 140, c -> {
            c.background(0x1E1E2E);
            c.color(0xFFFFFF);
            c.text(4, 12, 8, "Score: " + score);
            c.color(0xF5C211);
            c.circle(x, y, 4);
            c.color(0x9141AC);
            c.rect(bar - 14, 124, 28, 4);
        }, t -> bar = t.x);
    }
}
