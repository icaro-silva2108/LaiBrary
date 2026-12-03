package com.laibrary.controller;

import com.laibrary.animation.AnimationController;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainController {

    @FXML
    private Button libraryButton;

    @FXML
    private Button favoritesButton;

    @FXML
    private Button suggestionsButton;

    @FXML
    private Button profilesButton;

    @FXML
    private Button configsButton;

    @FXML
    public void initialize() {

        AnimationController.configureHover(libraryButton);
        AnimationController.configureHover(favoritesButton);
        AnimationController.configureHover(suggestionsButton);
        AnimationController.configureHover(profilesButton);
        AnimationController.configureHover(configsButton);
    }
}