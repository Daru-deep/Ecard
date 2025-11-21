package game;

public class Person {
	public String type;
	public Hund hund;
	public String name;
	public int point;
	public String playcard;
	public String side;

	public Table table;
	
	Person (String type,String name, int point, String playcard,String side,Hund hund,Table table){
	 this.type = type;
	 this.name = name;
	 this.point = point;
	 this.playcard = playcard;
	 this.side = side;
	 this.hund = hund;
	 this.table = table;
	}
	 public  String TestData() {
	return 	("このインスタンスでは" + this.name + this.playcard +this.side);
	 }
		
		 
	
	 public void getHandin(String side) {
     hund.handin(side) ;

	 }
}
