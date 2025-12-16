//General importing
import javafx.fxml.FXML;
import javafx.application.Platform;//To quit the application
import javafx.scene.control.Button;//importing buttons (I dont think so we used it)
import javafx.scene.text.Text;//importing texts
import javafx.scene.image.ImageView;//importing images
import javafx.event.ActionEvent;//For event based actions to perform
import javafx.animation.Animation;//for timelines
import javafx.animation.Timeline;//importing timelines
import javafx.animation.KeyFrame;//for seconds, millis keyframes
import javafx.animation.PauseTransition;//importing pause logic
import javafx.util.Duration;//seconds, millis (used currently)
import java.security.SecureRandom;

//Key Input Importing

import javafx.scene.input.KeyCode;//keyboard input
import javafx.scene.input.KeyEvent;//when keyboard key is pressed
import javafx.scene.Scene;//importing scene properties
import javafx.scene.layout.Pane;//importing containers
import javafx.scene.layout.AnchorPane;//importing containers

//User InterfaceAddress
//import javafx.scene.layout.Pane;

import javafx.scene.control.Slider;//importing sliders for volume control
import javafx.scene.control.CheckBox;//importing sliders for volume control

//Background Music

import javafx.scene.media.Media;//importing media for background music
import javafx.scene.media.MediaPlayer;//importing media player that will play the music
import java.io.File;//importing files to look for the music file we want to play and enjoy

//Storage
//import java.array.Array;

/*
javac --module-path "D:\OOP Game\Against Gravity\javafx-sdk-25\lib" --add-modules javafx.controls,javafx.media,javafx.fxml AgainstGravity.java AgainstGravityController.java Cloud2D.java RigidBody2D.java HealthChecker.java
java --module-path "D:\OOP Game\Against Gravity\javafx-sdk-25\lib" --add-modules javafx.controls,javafx.media,javafx.fxml AgainstGravity AgainstGravityController
*/

public class AgainstGravityController
{
	//FXML Variables
	final int totalCharacters = 5;
	@FXML private Text scoreText;
	@FXML private Text finalScoreText;
	@FXML ImageView character1;
	@FXML ImageView character2;
	@FXML ImageView character3;
	@FXML ImageView character4;
	@FXML ImageView character5;
	@FXML ImageView character6;
	@FXML ImageView character7;
	@FXML ImageView[] allCharactersImages;
	
	@FXML ImageView airTexture1;
	@FXML ImageView airTexture2;
	@FXML ImageView airTexture3;
	@FXML ImageView airTexture4;
	@FXML ImageView airTexture5;
	
	@FXML Timeline timeline;
    @FXML MediaPlayer musicPlayer;
	@FXML AnchorPane rootPane;
	
	SecureRandom random;
	//Clouds
	@FXML ImageView cloud1Texture;
	@FXML ImageView cloud2Texture;
	Cloud2D cloud1,cloud2;
	
	//FXML Menu
	@FXML Pane Menu;
	@FXML Pane gameMenu;
	@FXML Pane settingsMenu;
	@FXML Pane GameOverMenu;
	
	//Settings Menu
	double musicVolume = 100;
	double SFXVolume = 100;
	@FXML Slider volumeSlider;
	@FXML Slider SFXSlider;
	@FXML Text musicVolumeText;
	@FXML Text SFXVolumeText;
	
	//Difficulty Station
	@FXML CheckBox easyCheck;
	@FXML CheckBox mediumCheck;
	@FXML CheckBox hardCheck;
	@FXML ImageView heart1;
	@FXML ImageView heart2;
	@FXML ImageView heart3;
	@FXML ImageView heart4;
	@FXML ImageView heart5;
	@FXML ImageView[] hearts;
	Difficulty currentDifficulty = Difficulty.Easy;
	int chances = 5;
	HealthChecker healthChecker;
	
	//Other
	boolean gameStarted = false;
	int totalSteps = 50;
	int randomBum;
	float gravity = 9.98f;
	int done = 0;
	final int START_POSITION = -60;
	int score = 0;
	boolean gameOver = false;
	
	//RigidBody2D Characters
	private RigidBody2D rb1;
	private RigidBody2D rb2;
	private RigidBody2D rb3;
	private RigidBody2D rb4;
	private RigidBody2D rb5;
	RigidBody2D[] rigidbodies;
	@FXML Text text1;
	@FXML Text text2;
	@FXML Text text3;
	@FXML Text text4;
	@FXML Text text5;
	@FXML Text[] expectedKeysText; 

	@FXML
	public void initialize(){
		initialPanesSetup();
		setupBackgroundMusic();
		
		random = new SecureRandom();
		scoreText.setText("Score: 0");
		
		setupExpectedTexts();
		setupAirTexturesAndClouds();
	}
	void initialPanesSetup(){
		Menu.setVisible(true);
		gameMenu.setVisible(false);
		settingsMenu.setVisible(false);
		GameOverMenu.setVisible(false);
	}
	
	//Volume Slider + Music
	void setupBackgroundMusic(){
		File musicDir = new File("D:/OOP Game/Against Gravity/");
        File[] files = musicDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".mp3"));
		
		Media media = new Media(files[1].toURI().toString());//0 because we know only 1 song will be found that we've placed

        musicPlayer = new MediaPlayer(media);
		musicPlayer.play();
		
		volumeSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            musicVolume = newVal.doubleValue();
            musicVolumeText.setText("Music Volume: " + String.format("%.0f", musicVolume));
			musicPlayer.setVolume(volumeSlider.getValue() / 100);
        });
		SFXSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            SFXVolume = newVal.doubleValue();
            SFXVolumeText.setText("SFX Volume: " + String.format("%.0f", SFXVolume));
        });
	}
	
	void setupAirTexturesAndClouds(){
		cloud1 = new Cloud2D(cloud1Texture, -10 , 0.59f);
		cloud2 = new Cloud2D(cloud2Texture,-150 , 0.21f);
		
		allCharactersImages = new ImageView[7];
		allCharactersImages[0] = character1;
		allCharactersImages[1] = character2;
		allCharactersImages[2] = character3;
		allCharactersImages[3] = character4;
		allCharactersImages[4] = character5;
		allCharactersImages[5] = character6;
		allCharactersImages[6] = character7;
		
		cloud1.SummonCloud();
		cloud2.SummonCloud();
	}
	//Button to open settings page
	@FXML
	private void SettingsButton(ActionEvent event){
		Menu.setVisible(false);
		settingsMenu.setVisible(true);
	}
	//Button to change difficulty
	@FXML
	private void ChangeDifficulty(ActionEvent event){
		CheckBox clicked = (CheckBox)event.getSource();
		switch(clicked.getText()){
			case "Easy":{
				currentDifficulty = Difficulty.Easy;
				chances = 5;
				break;
			}
			case "Medium":{
				currentDifficulty = Difficulty.Medium;
				chances = 3;
				break;
			}
			case "Hard":{
				currentDifficulty = Difficulty.Hard;
				chances = 1;
				break;
			}
			default:{
				currentDifficulty = Difficulty.Easy;
			}
		}
		easyCheck.setSelected(currentDifficulty == Difficulty.Easy);
		mediumCheck.setSelected(currentDifficulty == Difficulty.Medium);
		hardCheck.setSelected(currentDifficulty == Difficulty.Hard);
		
		if(healthChecker == null)
			healthChecker = new HealthChecker(chances);
		else
			healthChecker.setChances(chances);
		SetupHearts();
	}
	//Button to close settings page and return to home page
	@FXML
	private void BackMenuButton(ActionEvent event){
		settingsMenu.setVisible(false);
		Menu.setVisible(true);
	}
	//Button to quit the application
	@FXML
	private void QuitGameButton(ActionEvent event){
		Platform.exit();
	}
	//Button to play/ start the game
	@FXML
	private void PlayButton(ActionEvent event){
		StartGame();
	}
	void StartGame(){
		Menu.setVisible(false);
		settingsMenu.setVisible(false);
		
		rootPane.setFocusTraversable(true);
		rootPane.requestFocus();
		rootPane.setOnKeyPressed(e -> handleKeyInput(e));
		
		gameMenu.setVisible(true);
		gameStarted = true;
		
		initial2DRigidbodies();
		if(healthChecker == null)
			healthChecker = new HealthChecker(chances);
		SetupHearts();
		RefreshText();
		KeepCheckingHearts();
	}
	void initial2DRigidbodies(){
		rb1 = new RigidBody2D(character1, 0.1f, -21, airTexture1);
		rb2 = new RigidBody2D(character2, 0.15f, 21, airTexture2);
		rb3 = new RigidBody2D(character3, 0.2f, 121, airTexture3);
		rb4 = new RigidBody2D(character4, 0.21f, 221, airTexture4);
		rb5 = new RigidBody2D(character5, 0.3f, 321, airTexture5);
		
		rb1.SetPosition(7, START_POSITION);
		rb2.SetPosition(13, START_POSITION);
		rb3.SetPosition(21, START_POSITION);
		rb4.SetPosition(29, START_POSITION);
		rb5.SetPosition(33, START_POSITION);
		
		rigidbodies = new RigidBody2D[totalCharacters];
		rigidbodies[0] = rb1;
		rigidbodies[1] = rb2;
		rigidbodies[2] = rb3;
		rigidbodies[3] = rb4;
		rigidbodies[4] = rb5;
		
		for(int i = 0;i<rigidbodies.length;i++)
			rigidbodies[i].EnableRb();
	}
	void RefreshText(){
		for(int i = 0;i<expectedKeysText.length;i++){
			expectedKeysText[i].setText(rigidbodies[i].expectedKey + "");
		}
	}
	void SetupHearts(){
		switch(currentDifficulty){
			case Difficulty.Easy:{
				chances = 5;
				hearts = new ImageView[chances];
				hearts[0] = heart1;
				hearts[1] = heart2;
				hearts[2] = heart3;
				hearts[3] = heart4;
				hearts[4] = heart5;
				break;
			}
			case Difficulty.Medium:{
				chances = 3;
				hearts = new ImageView[chances];
				hearts[0] = heart1;
				hearts[1] = heart2;
				hearts[2] = heart3;
				break;
			}
			case Difficulty.Hard:{
				chances = 1;
				hearts = new ImageView[chances];
				hearts[0] = heart1;
				break;
			}
		}
	}
	void setupExpectedTexts(){
		expectedKeysText = new Text[totalCharacters];
		expectedKeysText[0] = text1;
		expectedKeysText[1] = text2;
		expectedKeysText[2] = text3;
		expectedKeysText[3] = text4;
		expectedKeysText[4] = text5;
	}
	private void handleKeyInput(KeyEvent event) {
		if(gameOver)
			return;
		String keyPressed = event.getText().toUpperCase();
		
		String expeced = "";
		
		for(int i = 0;i<totalCharacters;i++){
			expeced = rigidbodies[i].expectedKey + "";
			
			if(rigidbodies[i].isReady && rigidbodies[i].Y_Value() < 470 && rigidbodies[i].Y_Value() > -110 && expeced.contains(keyPressed)){
				score += (600 - rigidbodies[i].Y_Value()) / 10;
				scoreText.setText("Score: " + score);
				
				randomBum = random.nextInt(7);
				rigidbodies[i].ManipulateThings(allCharactersImages[randomBum]);
				rigidbodies[i].AddUpwardForce(random.nextInt(360), ForceMode.Impulse);
				RefreshText();
			}
		}
    }
	void KeepCheckingHearts(){
		timeline = new Timeline(
			new KeyFrame(Duration.millis(250), e -> {
				for(int i = 0; i<chances;i++){
					hearts[i].setOpacity(i >= healthChecker.getChances() ? 0 : 1);
				}
				if(healthChecker.getChances() <= 0){
					finalScoreText.setText("Final Score: " + score);
					score = 0;
					GameOverMenu.setVisible(true);
					gameOver = true;
					timeline.stop();
				}
			})
		);
		timeline.setCycleCount(Animation.INDEFINITE);
		timeline.play();
	}
	@FXML 
	private void RestartButton(ActionEvent event){
		gameStarted = true;
		rigidbodies = null;
		healthChecker = null;
		
		StartGame();
		
		GameOverMenu.setVisible(false);
		gameOver = false;
	}
}
enum Difficulty{
	Easy,Medium,Hard,
}