public class HealthChecker{
	private static int chances;
	
	public HealthChecker(){
		
	}
	public HealthChecker(int chances){
		this.chances = chances;
	}
	
	public static void LowerChances(){
		chances--;
	}
	public static int getChances(){
		return chances;
	} 
	public static void setChances(int newChances){
		chances = newChances;
	}
}