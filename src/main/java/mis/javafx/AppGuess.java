package mis.javafx;

import javafx.animation.FadeTransition;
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
import javafx.util.Duration;

public class AppGuess extends Application {

    private Label countLabel;
    private Label hint;
    private Button guessBtn;
    TextField ansField;
    private GuessGame game = new GuessGame();

    @Override
    public void start(Stage stage) {

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(100));

        Label title = new Label("猜數字！");
        title.getStyleClass().add("game-title");
        grid.add(title, 0, 0, 2, 1);

        ansField = new TextField();
        grid.add(ansField, 0, 1);
        ansField.setOnAction(e -> {
            checkGuess();
        });
        countLabel = new Label("次數：");
        grid.add(countLabel, 1, 1);

        hint = new Label("請輸入1～100的數字");
        grid.add(hint, 0, 2);

        Button reBtn = new Button("重新開始");
        grid.add(reBtn, 0, 3);
        reBtn.setOnAction(e -> {
            restartGuess();
        });

        guessBtn = new Button("　猜　");
        grid.add(guessBtn, 1, 3);
        guessBtn.setOnAction(e -> {
            checkGuess();
        });

        Scene scene = new Scene(grid, 500, 300);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("猜數字遊戲");
        stage.setScene(scene);
        stage.show();

    }

    private void checkGuess() {

        try {
            int n = Integer.parseInt(ansField.getText());

            if (n < 1 || n > 100) {
                flashHint();
                hint.setText("請輸入1～100的數字！");
                
                return;
            }

            String result = game.guess(n);
            hint.setText(result);
            flashHint();

            countLabel.setText("次數：" + game.getCount());

            if (result.contains("答對")) {
                ansField.setDisable(true);
                guessBtn.setDisable(true);
            }
        } catch (NumberFormatException err) {
            flashHint();
            hint.setText("請輸入整數！");
            
        }

    }

    private void restartGuess() {
        game.restart();
        ansField.clear();
        countLabel.setText("次數：" + 0);
        hint.setText("請輸入1～100的數字");

        ansField.setDisable(false);
        guessBtn.setDisable(false);
        ansField.requestFocus();
    }

    private void flashHint() {
        hint.setOpacity(1.0);

        FadeTransition ft = new FadeTransition(Duration.millis(70), hint);
        ft.setFromValue(1.0);
        ft.setToValue(0.0);
        ft.setCycleCount(2);
        ft.setAutoReverse(true);
        ft.play();

    }

    public static void main(String[] args) {
        launch(args);
    }

}
