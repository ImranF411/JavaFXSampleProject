package application;

public class Boss extends Containers implements Comparable<Boss> {

	public int weaknessBossId;
	public Boss weaknessBoss;
	public String weapon;
	public int gameId;
	
	public Boss(int id, String name, String weapon, int weaknessBossId, int gameId) {
		super(id, name);
		this.weapon = weapon;
		this.weaknessBossId = weaknessBossId;
		this.gameId = gameId;
	}
	
	@Override
	public String toString() {
		return this.name;
	}
	
	@Override
	public int compareTo(Boss otherBoss) {
		return Integer.compare(id, otherBoss.id);
	}
}
