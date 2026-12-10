package mis.javafx;

public class GuessGame {

    private int ans;
    private int count;

    public GuessGame() {
        ans = (int) (Math.random() * 100) + 1;
        count = 0;
        System.out.println(ans);
    }

    public String guess(int n) {
        String guess;
        count += 1;

        if (n > ans) {
            guess = "太大了";
        } else if (n < ans) {
            guess = "太小了";
        } else {
            guess = "答對了！";
        }
        return guess;
    }

    public int getCount() {
        return count;
    }

    public void restart() {
        ans = (int) (Math.random() * 100) + 1;
        count = 0;
        System.out.println(ans);
    }

}
