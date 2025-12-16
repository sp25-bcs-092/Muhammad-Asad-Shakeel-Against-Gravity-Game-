import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
//Time based Events
import javafx.animation.Animation;//for timelines
import javafx.animation.Timeline;//importing timelines
import javafx.animation.KeyFrame;//for seconds, millis keyframes
import javafx.animation.PauseTransition;//importing pause logic
import javafx.util.Duration;//seconds, millis (used currently)
import java.util.Random;

public class Cloud2D{
	
		@FXML private ImageView cloud;
		@FXML private Timeline timeline;
		//cloud Properties
		float speed = 0.59f;// m/s
		
		public Cloud2D(ImageView Sprite, float xPosition){
			cloud = Sprite;
			cloud.setX(xPosition);
		}
		public Cloud2D(ImageView Sprite, float xPosition, float speed){
			cloud = Sprite;
			cloud.setX(xPosition);
			this.speed = speed;
		}
		
		public void SummonCloud(){
			timeline = new Timeline(
				new KeyFrame(Duration.millis(16), e -> {
					cloud.setX(cloud.getX() + speed);
					if(cloud.getX() > 700){
						cloud.setX(-250);
					}
				})
			);
			timeline.setCycleCount(Animation.INDEFINITE); // Repeat indefinitely until stopped
			timeline.play(); // Start the loop
		}
}
