package application;
	
import java.util.Collections;

import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			StringBuilder orderSb = new StringBuilder();
			//Create sample label to react to choice box change event.
			Label selectLabel = new Label("Please select a series.");
			selectLabel.setTranslateX(20);
			selectLabel.setTranslateY(120);
			
			//Series label
			Label seriesLabel = new Label("Series:");
			seriesLabel.setTranslateX(20);
			seriesLabel.setTranslateY(20);
			
			//Series select choice box
			ChoiceBox<Series> seriesBox = new ChoiceBox<>();
			seriesBox.getItems().addAll(
					new Series(0, "Classic"),
					new Series(1, "X"),
					new Series(2, "Zero"),
					new Series(3, "ZX")
			);
			
			//Games label
			Label gamesLabel = new Label("Game:");
			gamesLabel.setTranslateX(20);
			gamesLabel.setTranslateY(60);
			gamesLabel.setVisible(false);
			
			//Games select choice box
			ChoiceBox<Game> gamesBox = new ChoiceBox<>();
			gamesBox.setVisible(false);
			
			seriesBox.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Series>(){

				@Override
				public void changed(ObservableValue<? extends Series> arg0, Series arg1,
						Series arg2) {
					gamesBox.getItems().clear();
					if(arg2 != null) {
						var res = Repository.SelectGames(arg2.id);
						if(res.size() > 0) {
							gamesBox.getItems().addAll(res);
							gamesLabel.setVisible(true);
							gamesBox.setVisible(true);
							selectLabel.setText("Please select a game.");
						} else {
							selectLabel.setText("Sorry, that series hasn't been implemented yet.\nPlese try a different series.");
						}
					} else {
						gamesLabel.setVisible(false);
						gamesBox.setVisible(false);
						selectLabel.setText("Sorry, that series hasn't been implemented yet.\nPlese try a different series.");
					}
				}
			});
			seriesBox.setTranslateX(120);
			seriesBox.setTranslateY(20);
			
			gamesBox.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Game>() {
				@Override
				public void changed(ObservableValue<? extends Game> arg0, Game arg1,
						Game arg2) {
					orderSb.setLength(0);
					if(arg2 != null) {
						var res = Repository.SelectBosses(arg2.id);
						if(res.size() > 0) {
							Collections.shuffle(res);
							orderSb.append("Your boss order is...\n");
							for(Boss b:res) {
								orderSb.append(b.toString());
								orderSb.append("\n");
							}
							orderSb.append("~~~~~~~~~~~~~~~\n");
							orderSb.append("Enjoy your run!");
						} else {
							orderSb.append("Sorry, that game hasn't been implemented yet.\n");
							orderSb.append("Please select a different game.");
						}
					} else {
						orderSb.append("Sorry, that game hasn't been implemented yet.\n");
						orderSb.append("Please select a different game.");
					}
					selectLabel.setText(orderSb.toString());
				}
			});
			gamesBox.setTranslateX(120);
			gamesBox.setTranslateY(60);

			//Group series choice box and label
			Group seriesGroup = new Group(seriesBox, seriesLabel, selectLabel);
			
			Group gamesGroup = new Group(gamesBox, gamesLabel);
			
			Group superGroup = new Group(seriesGroup, gamesGroup);
			Scene scene = new Scene(superGroup,400,400);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			
			primaryStage.setTitle("Sample Project");
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
