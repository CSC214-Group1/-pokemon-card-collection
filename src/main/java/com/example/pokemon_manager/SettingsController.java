package com.example.pokemon_manager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;

import java.io.IOException;
import java.net.URL;
import java.util.*;

public class SettingsController {
    @FXML
    private Button selectCollectionBtn;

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

    @FXML
    private void initialize() {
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
}
