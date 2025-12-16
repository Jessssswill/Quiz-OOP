package Main;

public class HeavyComponent extends ManufacturedItem{
	
	private static int count = 1;
	public HeavyComponent(double weightKg) {
		super(String.format("H-%04d", count), weightKg);
		count++;
	}
	@Override
	public boolean runQualityCheck() {
		return Math.random() < 0.8;
	}
}
