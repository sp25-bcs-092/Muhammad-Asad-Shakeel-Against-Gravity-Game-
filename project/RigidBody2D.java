import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.animation.Animation;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import java.security.SecureRandom;

enum ForceMode{
	Impulse,Acceleration,
}

public class RigidBody2D{
	//FXML Variables
	@FXML ImageView rb;
	@FXML ImageView reservedImage;
	@FXML ImageView airTexture;
	@FXML Timeline timeline;
	@FXML Timeline timeline2;
	@FXML Timeline waiting;
	HealthChecker healthChecker = new HealthChecker();
	
	//Others
	private float mass = 1.0f;
	private float velocity = 0.0f;
	private float acceleration = 0.0f;
	private float gravity = 9.98f;
	private boolean isEnabled = false;
	boolean isActive = true;
	public boolean isReady = true;
	//Key Specifics A = 65 & Z = 90;
	public char expectedKey = 72;
	int min = 65;//A
	int max = 65;//Z
	//Lambda Trash Storage
	float forceInNewton;
	int currentRotation = 0;
	int iterations = 0;
	
	//Sets the rigidbody and its mass + the air texture
	RigidBody2D(ImageView object, float mass, int startRotation, ImageView airTexture){
		rb = object;
		this.airTexture = airTexture;
		this.airTexture.setOpacity(0);
		if(mass <= 0.0f)
			this.mass = 1.0f;
		else
			this.mass = mass;
		currentRotation = startRotation;
	}
	//Sets the rigidbody and mass of 1kg + the air texture
	RigidBody2D(ImageView object, ImageView airTexture){
		rb = object;
		mass = 1.0f;
		this.airTexture = airTexture;
		this.airTexture.setOpacity(0);
	}
	void KeepIncreasingGravity(){
		Timeline timel = new Timeline(
			new KeyFrame(Duration.seconds(5), e ->{
				gravity += 1.0f;
			})
		);
		timel.setCycleCount(Animation.INDEFINITE); // Repeat indefinitely until stopped
        timel.play(); // Start the loop
	}
	public void EnableRb(){
		KeepIncreasingGravity();
		if(gravity < 0)
			gravity *= -1;
		if (timeline != null) {
            timeline.stop();
        }
		isEnabled = true;
		
		RefreshExpectedKey();
		
		timeline = new Timeline(
			new KeyFrame(Duration.millis(16), e -> {
				//velocity += (mass * gravity * speedManipulator);//The velocity or acceleration the object has gained while falling
				//acceleration += ((gravity * speedManipulator) / mass);
				rb.setY(rb.getY() + (gravity * mass));//F = ma 
				rb.setRotate((gravity > 0 ? currentRotation++ : currentRotation--) / mass);
				if(!isEnabled || rb.getY() > 470){
					//System.out.println("GAME OVER! with " + iterations + "iterations");
					gravity = 9.98f;
					healthChecker.LowerChances();
					timeline.stop();
				}
			})
		);
		timeline.setCycleCount(Animation.INDEFINITE); // Repeat indefinitely until stopped
        timeline.play(); // Start the loop
	}
	public void DisableRb(){
		isEnabled = false;
	}
	public void SetActive(boolean activeState){
		isActive = activeState;
		if(isActive){
			EnableRb();
		}
		else{
			DisableRb();
		}
	}
	
	public void AddUpwardForce(float newtonForce, ForceMode forceMode){
		isReady = false;
		RefreshExpectedKey();
		gravity *= -2.1f;
		airTexture.setOpacity(1);
		waiting = new Timeline(
			new KeyFrame(Duration.seconds(3), h ->{
					if(rb.getY() < -110){
						gravity /= -2.5f;
						//System.out.println("Reached Top, Gravity:" + gravity);
						rb.setImage(reservedImage.getImage());
						isReady = true;
						airTexture.setOpacity(0);
						waiting.stop();
					}
			})
		);
		waiting.setCycleCount(Animation.INDEFINITE); // Repeat indefinitely until stopped
        waiting.play(); // Start the loop
	}
	void RefreshExpectedKey(){
		SecureRandom random = new SecureRandom();
		int randomNumber = random.nextInt(25) + 65;
		expectedKey = (char)randomNumber;
	}
	public void SetPosition(int x,int y){
		rb.setX(x);
		rb.setY(y);
	}
	public boolean IsEnabled(){
		return isEnabled;
	}
	public double X_Value(){
		return rb.getX();
	}
	public double Y_Value(){
		return rb.getY();
	}
	
	void Manipulate(ImageView newSprite, float newMass){
		rb = newSprite;
		if(newMass > 0 && newMass != mass)
			mass = newMass;
	}
	void Manipulate(ImageView newSprite){
		rb = newSprite;
	}
	
	public void ManipulateThings(ImageView newSprite){
		reservedImage = newSprite;
	}
	public void ManipulateThings(ImageView newSprite, float newMass){
		reservedImage = newSprite;
		if(newMass > 0 && newMass != mass)
			mass = newMass;
	}
}