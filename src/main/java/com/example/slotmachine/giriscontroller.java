package com.example.slotmachine;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.HashMap;

public class giriscontroller {

    @FXML private Slider balanceSlider;
    @FXML private Label sliderValueLabel;
    @FXML private Button loginButton;
    @FXML private Label errorLabel;
    @FXML private TextField nameTextField;
    @FXML private PasswordField passwordField;

    public static HashMap<String, Integer> moneyDefteri = new HashMap<>();
    public static HashMap<String, String> passwordDefteri = new HashMap<>();

    @FXML
    public void initialize() {
        balanceSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            int currentVal = newValue.intValue();
            sliderValueLabel.setText(currentVal + " $");
        });
    }

    @FXML
    private void handleLogin() throws IOException {
        String name = nameTextField.getText().trim();

        String passwordFieldText = "";
        if (passwordField != null) {
            passwordFieldText = passwordField.getText();
        }

        if (name.isEmpty() || passwordFieldText.isEmpty()) {
            errorLabel.setText("Username or password can not be empty! :)");
            return;
        }

        int gonderilecekBakiye;

        if (moneyDefteri.containsKey(name)) {
            String accuratePass = passwordDefteri.get(name);

            if (!accuratePass.equals(passwordFieldText)) {
                errorLabel.setText("Wrong password.");
                return;
            }
            gonderilecekBakiye = moneyDefteri.get(name);
            errorLabel.setText("");
        } else {
            gonderilecekBakiye = (int) balanceSlider.getValue();
            moneyDefteri.put(name, gonderilecekBakiye);
            passwordDefteri.put(name, passwordFieldText);
            errorLabel.setText("");
        }
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 800, 580);
            HelloController mainController = fxmlLoader.getController();
            mainController.setPlayerData(name, gonderilecekBakiye);
            Stage currentStage = (Stage) loginButton.getScene().getWindow();
            currentStage.setScene(scene);
            currentStage.setTitle("Slot Machine - Player: " + name);
            currentStage.show();

        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("FXML Loading Error!");
        }
    }
}