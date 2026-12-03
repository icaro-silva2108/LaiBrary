package com.laibrary.animation;

import javafx.animation.Interpolator;
import javafx.animation.Transition;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class ContentAreaAnimationController {

    public static void contentAreaConfigureHover(Button button) {

        Color defaultColor = Color.web("#2B2D31");
        Color hoverColor = Color.web("#FFFFFF");
        Color defaultTextColor = Color.web("#94a3b8");
        Color hoverTextColor = Color.web("#2B2D31");
        CornerRadii radius = new CornerRadii(10);
        Duration duration = Duration.millis(250);

        button.setBackground(new Background(new BackgroundFill(defaultColor, radius, Insets.EMPTY)));
        button.setTextFill(defaultTextColor);
        button.setOnMouseEntered(
                e -> animateButtonBackground(
                        button,
                        defaultColor,
                        hoverColor,
                        defaultTextColor,
                        hoverTextColor,
                        radius,
                        duration
                )
        );
        button.setOnMouseExited(
                e -> animateButtonBackground(
                        button,
                        hoverColor,
                        defaultColor,
                        hoverTextColor,
                        defaultTextColor,
                        radius,
                        duration
                )
        );
    }

    private static void animateButtonBackground(
            Button button,
            Color initialColor,
            Color endingColor,
            Color initialTextColor,
            Color endingTextColor,
            CornerRadii radius,
            Duration duration) {

        Transition transition = new Transition() {
            {
                setCycleDuration(duration);
                setInterpolator(Interpolator.EASE_BOTH);
            }

            @Override
            protected void interpolate(double frac) {

                Color currentColor = initialColor.interpolate(endingColor, frac);
                Color currentTextColor = initialTextColor.interpolate(endingTextColor, frac);
                button.setBackground(new Background(new BackgroundFill(currentColor, radius, Insets.EMPTY)));
                button.setTextFill(currentTextColor);
            }
        };
        transition.play();
    }
}