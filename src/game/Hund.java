package game;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class Hund {

	ArrayList<String> turnhand = new ArrayList<String>();
	private Map<Integer,String> cards = new HashMap<Integer,String>();

	public void handin(String side) {
		
		cards.put(0, "Null");
		if (side == "slave") {//手札を登録
			cards.put(1, "SLAVE");
			cards.put(2, "CITYZEN");
			cards.put(3, "CITYZEN");
			cards.put(4, "CITYZEN");
			cards.put(5, "CITYZEN");
		} else if (side == "emperor") {
			cards.put(1, "EMPEROR");
			cards.put(2, "CITYZEN");
			cards.put(3, "CITYZEN");
			cards.put(4, "CITYZEN");
			cards.put(5, "CITYZEN");
		}
	}

	public String getCard(int no) {
		return this.cards.get(no);
	}
	
	public void setHand(int no,String card) {
		cards.put(no, card);
	}

	public void trashCard(int cachCard) {
		setHand(cachCard, "Null");
	}

	public String handList() {//hundのリストを出力

		StringBuilder sb = new StringBuilder();

		for (int i = 1; i <= 5; i++) {
			if (getCard(i) == "Null") {
				continue;
			} else {
				sb.append("No" + i + "." + getCard(i) + "\n");
				
			}
		}

		String s = sb.toString();
		return s;
	}

	public int countCard() {
		turnhand.clear();
		for (int i = 1; i <= 5; i++) {
			if (getCard(i) == "Null") {
				continue;
			} else {
				turnhand.add("");
			}
		}
		int rest = turnhand.size();
		return rest;
	}

	public void refrashCard(String side) {
		this.cards.clear();
		handin(side);
	}
}