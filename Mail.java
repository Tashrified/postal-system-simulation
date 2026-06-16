public class Mail {
	
	private boolean isProcessed;
	private int length, width, height, zipCode;
	private double weight;
	private String type;


	public Mail() {
		setHeight((int)(Math.random() * 5) + 1);
		setLength((int)(Math.random() * 5) + 1);
		setWidth((int)(Math.random() * 5) + 1);
		setZipCode((int)(Math.random() * 3) + 1);
	}
	
	public String getType() {
		return type;
	}
	
	public double getWeight() {
		return weight;
	}
	
	public int getLength() {
		return length;
	}
	
	public int getWidth() {
		return width;
	}
	
	public int getHeight() {
		return height;
	}
	
	public int getZipCode() {
		return zipCode;
	}
	
	public void setLength(int length) {
		this.length = length;
	}
	
	public void setWidth(int width) {
		this.width = width;
	}
	
	public void setHeight(int height) {
		this.height = height;
	}
	
	public void setZipCode(int zipCode) {
		this.zipCode = zipCode;
	}
	
	public void setWeight(double weight) {
		this.weight = weight;
	}
	
	public void setType(String type) {
		this.type = type;
	}

	public boolean getIsProcessed() {
		return isProcessed;
	}

	public void setIsProcessed(boolean b) {
		isProcessed = b;
	}
}
