package game;

public class SuperPerson {
	
	public String name;
	public int point;
	public String playcard;
	public String side;

	SuperPerson (String name, int point, String playcard,String side){
	
	 this.name = name;
	 this.point = point;
	 this.playcard = playcard;
	 this.side = side;
	 
	}
	 public  String TestData() {
	return 	("このインスタンスでは" + this.name + this.playcard +this.side);
	 }
}
