package com.example.pokemon_manager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.*;

public class SettingsController {
    @FXML
    private Button selectCollectionBtn;

    @FXML
    private Label usernameLabel;

    @FXML
    private ImageView profilePictureImage;

    @FXML
    private ImageView largerProfilePictureImage;

    // TODO: This method already exists in CollectionController.java
        // refactor so it only exists in one central place
    protected String getUserSelection(String name, String prompt, List<String> choices) {
        ChoiceDialog<String> dialog = new ChoiceDialog<>(choices.isEmpty() ? null : choices.get(0), choices);

        dialog.setTitle(name);
        dialog.setGraphic(null);
        dialog.setHeaderText(null);
        dialog.setContentText(prompt);
        Optional<String> result = dialog.showAndWait();

        return result.orElse(null);
    }

    // TODO: same for this method (already exists in CollectionController)
    protected String getUserInput(String name, String prompt) {
        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle(name);
        dialog.setGraphic(null);
        dialog.setHeaderText(null);
        dialog.setContentText(prompt);

        Optional<String> result = dialog.showAndWait();

        return result.orElse(null);
    }

    @FXML
    private void initialize() throws FileNotFoundException {
        usernameLabel.setText(MainApplication.user.getUsername());
        usernameLabel.setText(MainApplication.user.getUsername());
        FileInputStream url = new FileInputStream(MainApplication.user.getProfilePicturePath());
        profilePictureImage.setImage(new Image(url));

        // if user has selected a collection, the button will reflect
        if (MainApplication.user.isHasSelectedCollection())
            selectCollectionBtn.setText(MainApplication.user.getCurrentCollection() + " *");
    }

    @FXML
    protected void onSelectCollectionBtnClick(ActionEvent event) throws IOException {
        // prompts to select collection
        String result = getUserSelection("Collection List", "Select collection:", MainApplication.user.getCollectionNames());
        MainApplication.user.setCurrentCollection(result); // setting currentCollection
        MainApplication.user.setHasSelectedCollection(true);

        // loads collection
        MainApplication.loadNewScene(event, "collection.fxml"); // loads initial
    }

    private Map<String, String> themes = new HashMap<>(){{
        put("Dark", "themes/dark.css");
        put("Light", "themes/light.css");
        put("Brian", "themes/brian.css");
    }};


    @FXML
    protected void onLogoutBtnClick(ActionEvent event) throws IOException {
        MainApplication.loadNewScene(event, "login.fxml");
    }

    @FXML
    protected void onThemeChangeBtnClick(ActionEvent event) throws IOException {
        List<String> choices = new ArrayList<>(){{
            add("Dark");
            add("Light");
            add("Brian");
        }};

        // Getting choice from user
        String themeChoice = getUserSelection("Change Theme", "Select a theme", choices);
        String cssPath = themes.get(themeChoice);

        // Changing theme
        MainApplication.setSelectedTheme(themeChoice);
        URL stylesheet = getClass().getResource(cssPath);
        if (stylesheet == null) throw new IllegalStateException(cssPath);

        Node source = (Node) event.getSource();
        source.getScene().getRoot()
                .getStylesheets()
                .setAll(stylesheet.toExternalForm());
    }

    @FXML
    protected void onChangeProfilePictureBtnClick(ActionEvent event) throws IOException {
        // Prompting from pre-selected images from /profiles folder
        List<String> choices = new ArrayList<>(){{
            add("Ash");
            add("Cynthia");
            add("Ghetsis");
            add("Misty");
            add("Pikachu");
            add("Clemont");
        }};

        String choice = getUserSelection("Change Profile Picture", "Select a new profile", choices);

        // Setting profile image to selection
        MainApplication.user.setProfilePicturePath("src/main/resources/com/example/pokemon_manager/profiles/" + choice + ".png");
        FileInputStream url = new FileInputStream("src/main/resources/com/example/pokemon_manager/profiles/" + choice + ".png");
        Image image = new Image(url);
        profilePictureImage.setImage(image);
        largerProfilePictureImage.setImage(image);
    }

    @FXML
    protected void onChangeUsernameBtnClick() {
        String newUsername = getUserInput("Change Username", "Enter new username");
        if (!newUsername.isEmpty())
            MainApplication.user.setUsername(newUsername);

        // Updating UI
        usernameLabel.setText(MainApplication.user.getUsername());
    }

    @FXML
    protected void onChangePasswordBtnClick() {
        // will do nothing for now
        getUserInput("Change Password", "Enter new password");
    }
}
