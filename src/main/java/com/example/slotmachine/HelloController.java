package com.example.slotmachine;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.util.Random;
import javafx.scene.image.Image;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloController {

    @FXML private Pane mainPane;
    @FXML private ImageView slotCaseImage;
    @FXML private HBox slotContainer;
    @FXML private ImageView slot1;
    @FXML private ImageView slot2;
    @FXML private ImageView slot3;
    @FXML private Button spinButton;
    @FXML private Label slotBalanceLabel;
    @FXML private Label sliderValueLabel;
    @FXML private ImageView slotLeverImage;
    @FXML private Button logoutButton;
    @FXML Label winLabel;
    private int balance;
    private String playerName;
    private final String[] images={"images/777.png","images/cheryychery.png","images/grape.png","images/lemon.png","images/diamond.png","images/watermelon.png"};
    private int res1;
    private int res3;
    private int res2;




    @FXML
    private void handleSpin() {
        winLabel.setText("");
        if (this.balance<100){
            slotBalanceLabel.setText("0$ there is no bucks sory.");
            return;
        }
        if(this.balance>=100) {
            this.balance -= 100;
            slotBalanceLabel.setText(this.balance + "$");
        }
        else{
            slotBalanceLabel.setText("0$-There is no bucks sorryy");
        }
        slotLeverImage.setImage(new Image(getClass().getResourceAsStream("images/kolas.png")));
        Random random= new Random();
        Timeline timeline=new Timeline(new KeyFrame(Duration.millis(75),event -> {
            int res1=random.nextInt(images.length);
            int res2=random.nextInt(images.length);
            int res3=random.nextInt(images.length);
            int i4=random.nextInt(images.length);
            int i5=random.nextInt(images.length);
            slot1.setImage(new Image(getClass().getResourceAsStream(images[res1])));
            slot2.setImage(new Image(getClass().getResourceAsStream(images[res2])));
            slot3.setImage(new Image(getClass().getResourceAsStream(images[res3])));
        }));
        timeline.setCycleCount(15);
        timeline.setOnFinished(event -> {
            res1 = random.nextInt(images.length);
            res2 = random.nextInt(images.length);
            res3 = random.nextInt(images.length);
            slot1.setImage(new Image(getClass().getResourceAsStream(images[res1])));
            slot2.setImage(new Image(getClass().getResourceAsStream(images[res2])));
            slot3.setImage(new Image(getClass().getResourceAsStream(images[res3])));
            slotLeverImage.setImage((new Image(getClass().getResourceAsStream("images/kolyuk.jpg"))));
            if (res1 == res2 && res2 == res3) {
                if (res1 == 0) {
                    this.balance += 2000;
                    winLabel.setStyle("-fx-text-fill: #2ecc71;-fx-font-weight: bold");
                    winLabel.setText("JACKPOOOTTT! $2000 Good job ♥");
                } else if (res1 == 4) {
                    this.balance += 1000;
                    winLabel.setStyle("-fx-text-fill: #2ecc71;-fx-font-weight: bold");
                    winLabel.setText("You hit $1000 Good job :D");
                } else {
                    this.balance += 500;
                    winLabel.setStyle("-fx-text-fill: #2ecc71;-fx-font-weight: bold");
                    winLabel.setText("You hit 500$ Good job :)");
                }
            } else if (res1 == res2 || res1 == res3 || res2 == res3) {
                boolean doubleSeven = (res1 == 0 && res2 == 0) || (res1 == 0 && res3 == 0) || (res2 == 0 && res3 == 0);
                boolean doubleDiamond = (res1 == 4 && res2 == 4) || (res1 == 4 && res3 == 4) || (res2 == 4 && res3 == 4);
                if (doubleSeven || doubleDiamond) {
                    this.balance += 250;
                    winLabel.setStyle("-fx-text-fill: #46cc2e;-fx-font-weight: bold");
                    winLabel.setText("You gain $250 Good job :)");
                } else {
                    winLabel.setText("No luck this game try again ha ha ha  ");
                }
                slotBalanceLabel.setText(this.balance + "$");
                if (res1 != res2 && res1 != res3 && res2 != res3) {
                    winLabel.setText("No luck this game try again");
                }


                // Senin mevcut bakiye basma satırın bunun hemen altında kalacak:
                slotBalanceLabel.setText(this.balance + " $");

            }

        });
        timeline.play();
    }
public void setPlayerData(String name, int initialBalance) {
    this.playerName=name;
    this.balance=initialBalance;
    if (slotBalanceLabel != null) slotBalanceLabel.setText(initialBalance + " $");
}
    @FXML
    private void handleLogout() {
            try {
                if (this.playerName != null && !this.playerName.isEmpty()) {
                    giriscontroller.moneyDefteri.put(this.playerName, this.balance);
                }
            this.playerName = "";
            this.balance = 0;
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/slotmachine/girisekrani.fxml"));
            Scene girisScene = new Scene(fxmlLoader.load());
            Stage currentStage = (Stage) slotBalanceLabel.getScene().getWindow();
            currentStage.setScene(girisScene);
            currentStage.setTitle("Casino Login");
            currentStage.show();
            System.out.println(playerName + " log out!");

        } catch (Exception e) {
            System.out.println("An eror while Logout  : " + e.getMessage());
        }
    }
}