package hust.soict.it2.aims.disc;

public class DigitalVideoDisc {
	private String title;
	private String category;
	private String director;
	private int length;
	private float cost;
	private static int nbDigitalVideoDiscs = 0;
	private int id;
	
	public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
		super();
		this.title = title;
		this.category = category;
		this.director = director;
		this.length = length;
		this.cost = cost;
		this.id = ++nbDigitalVideoDiscs;
	}
	public DigitalVideoDisc(String category, String director, String title, float cost) {
		super();
		this.category = category;
		this.director = director;
		this.title = title;
		this.cost = cost;
		this.id = ++nbDigitalVideoDiscs;
	}
	public DigitalVideoDisc(String title, String category, float cost) {
		super();
		this.title = title;
		this.category = category;
		this.cost = cost;
		this.id = ++nbDigitalVideoDiscs;
	}
	public DigitalVideoDisc(String title) {
		super();
		this.title = title;
		this.id = ++nbDigitalVideoDiscs;
	}
	@Override
	public String toString() {
		return "DVD - " + title + " - " + category + " - " + director + " - " + length + ": " + cost + " $";
	}

	public boolean isMatch(String title) {
		if (this.title == null || title == null) return false;
		String[] keywords = title.trim().toLowerCase().split("\\s+");
		String lowerTitle = this.title.toLowerCase();
		for (String word : keywords) {
			if (!word.isEmpty() && lowerTitle.contains(word)) {
				return true;
			}
		}
		return false;
	}
	public String getTitle() {
		return title;
	}
	public String getCategory() {
		return category;
	}
	public String getDirector() {
		return director;
	}
	public int getLength() {
		return length;
	}
	public float getCost() {
		return cost;
	}

	public int getId() {
		return id;
	}

	public void setTitle(String title) {
		this.title = title;
	}
}
