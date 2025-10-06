package application;

public class Game extends Containers{
	public int releaseYr;
	public String platforms;
	public int seriesId;
	public Game(int id, String name, int releaseYr, String platforms, int seriesId) {
		super(id, name);
		this.releaseYr = releaseYr;
		this.platforms = platforms;
		this.seriesId = seriesId;
	}
	
	public String toFullString() {
		StringBuilder sb = new StringBuilder(this.name);
		sb.append(" (" + this.releaseYr + ") - released on " + this.platforms);
		return sb.toString();
	}
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder(this.name);
		sb.append(" (" + this.releaseYr + ")");
		return sb.toString();	
	}
}
