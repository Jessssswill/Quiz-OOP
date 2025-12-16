package Main;

public abstract class ManufacturedItem {

	private String serialNumber;
	private double weightKg;
	
	public ManufacturedItem(String serialNumber, double weightKg) {
		this.serialNumber = serialNumber;
		this.weightKg = weightKg;		
	}
	
	public String getItemID() {
		return serialNumber;
	}
	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}
	protected double getWeight() {
		return weightKg;
	}
	public void setWeightKg(double weightKg) {
		this.weightKg = weightKg;
	}
	
	public abstract boolean runQualityCheck();
	
}
