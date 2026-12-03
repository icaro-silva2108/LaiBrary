package com.laibrary.controller;

import com.laibrary.animation.ContentAreaAnimationController;
import com.laibrary.animation.SidebarAnimationController;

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
    private Button filterButton;

    @FXML
    private Button sortButton;

    @FXML
    public void initialize() {

        SidebarAnimationController.sidebarConfigureHover(libraryButton);
        SidebarAnimationController.sidebarConfigureHover(favoritesButton);
        SidebarAnimationController.sidebarConfigureHover(suggestionsButton);
        SidebarAnimationController.sidebarConfigureHover(profilesButton);
        SidebarAnimationController.sidebarConfigureHover(configsButton);

        ContentAreaAnimationController.contentAreaConfigureHover(filterButton);
        ContentAreaAnimationController.contentAreaConfigureHover(sortButton);
    }
}