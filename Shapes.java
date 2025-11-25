public class Shapes {
    public static void main(String[] args) {
        // Task 1: Draw a regular shape
        Turtle turtle = new Turtle();
        int n = 0;
        while (n < 6) {
        turtle.forward(50);
        turtle.left(60);
        n += 1;
        }
        turtle.forward(200);
        // Task 2: Draw a regular shape many times
        int i = 0;
        int i2 = 0;
        while (i2 < 36) {
            while (i < 6) {
            turtle.forward(50);
            turtle.left(60);
            i += 1;
        }
        turtle.right(10);
        i2 += 1;
        i = 0;
        }
        turtle.forward(200);
        // Task 3: How many times does Turtle turn!
        int x = 0;
        int x2 = 0;
        int turnNum = 0;
        while (x2 < 36) {
            while (x < 6) {
            turtle.forward(50);
            turtle.left(60);
            turnNum += 1;
            x += 1;
        }
        turtle.right(10);
        turnNum += 1;
        x2 += 1;
        x = 0;
        }
        System.out.println("Turtle has turned " + turnNum + " times");
        // Extension 1:


        // Extension 2:

    }
}
