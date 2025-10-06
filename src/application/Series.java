package application;

public class Series extends Containers{
	public Series(int id, String name) {
		super(id, name);
	}
	
	@Override
	public String toString(){
		return this.name;
	}
}
