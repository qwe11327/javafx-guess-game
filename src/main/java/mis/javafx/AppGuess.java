package mis.javafx;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class AppGuess extends Application {

    private int ans;
    private int count;
    private Label countLabel;
    private Label hint;
    TextField ansField;
    private GuessGame game = new GuessGame();

    @Override
    public void start(Stage stage) {

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(25));

        Label title = new Label("猜數字！");
        grid.add(title, 0, 0, 2, 1);

        ansField = new TextField();
        grid.add(ansField, 0, 1);

        countLabel = new Label("次數：");
        grid.add(countLabel, 1, 1);

        hint = new Label("請輸入1～100的數字");
        grid.add(hint, 0, 2);

        Button reBtn = new Button("重新開始");
        grid.add(reBtn, 0, 3);
        reBtn.setOnAction(e -> {
            restartGuess();
        });

        Button guessBtn = new Button("　猜　");
        grid.add(guessBtn, 1, 3);
        guessBtn.setOnAction(e -> {
            checkGuess();
        });

        Scene scene = new Scene(grid, 360, 220);
        stage.setTitle("猜數字！");
        stage.setScene(scene);
        stage.show();

    }

    private void checkGuess() {

        try {
            int n = Integer.parseInt(ansField.getText());

            if (n < 1 || n > 100) {
                hint.setText("請輸入1～100的數字！");
                return;
            }

            String result = game.guess(n);
            hint.setText(result);
            countLabel.setText("次數：" + game.getCount());

        } catch (NumberFormatException err) {
            hint.setText("請輸入整數！");
        }

    }

    private void restartGuess() {
        game.restart();
        ansField.clear();
        countLabel.setText("次數：" + 0);
        hint.setText("請輸入1～100的數字");
    }

    public static void main(String[] args) {
        launch(args);
    }

}
