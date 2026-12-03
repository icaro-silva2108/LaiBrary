package com.laibrary.animation;

import javafx.animation.Interpolator;
import javafx.animation.Transition;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class SidebarAnimationController {

    public static void sidebarConfigureHover(Button button) {

        Color defaultColor = Color.web("#2B2D31");
        Color hoverColor = Color.web("#FFFFFF");
        Color defaultTextColor = Color.web("#94a3b8");
        Color hoverTextColor = Color.web("#2B2D31");
        CornerRadii radius = new CornerRadii(10);
        Duration duration = Duration.millis(250);
        Text buttonText = new Text(button.getText());

        button.setText("");
        button.setGraphic(buttonText);
        buttonText.setFill(defaultTextColor);

        button.setBackground(new Background(new BackgroundFill(defaultColor, radius, Insets.EMPTY)));
        button.setOnMouseEntered(
                e -> animateButtonBackground(
                    button,
                    defaultColor,
                    hoverColor,
                    buttonText,
                    defaultTextColor,
                    hoverTextColor,
                    radius,
                    duration,
                    1
                )
        );
        button.setOnMouseExited(
                e -> animateButtonBackground(
                    button,
                    hoverColor,
                    defaultColor,
                    buttonText,
                    hoverTextColor,
                    defaultTextColor,
                    radius,
                    duration,
                    -1
                )
        );
    }

    private static void animateButtonBackground(
            Button button,
            Color initialColor,
            Color endingColor,
            Text buttonText,
            Color initialTextColor,
            Color endingTextColor,
            CornerRadii radius,
            Duration duration,
            int direction) {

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

                buttonText.setTranslateX(10 + 10 * frac * direction);
                buttonText.setFill(currentTextColor);
            }
        };
        transition.play();
    }
}