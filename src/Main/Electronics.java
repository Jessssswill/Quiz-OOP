package Main;

public class Electronics extends ManufacturedItem{

	private static int count = 1;
	public Electronics(double weightKg) {
		super(String.format("E-%04d", count), weightKg);
		count++;
	}
	
	@Override
	public boolean runQualityCheck() {
		if(getWeight() > 10.0) {
			return false;
		}else {
			return true;
		}
	}
}
