package game;

import java.util.Random;
import java.util.Scanner;

public class Table {

	public int cardin;

	public void playCard(Person person) {//カードのプレイを纏めた処理

		if (person.type == "player") {
			System.out.println("_____________________________________\n ");
			int restcard = person.hund.countCard();
			System.out.println("SelectCard");
			System.out.println("残りの手札は" + restcard + "枚です");
			System.out.println(person.hund.handList());
			playerSelectCard(person);
			person.playcard=person.hund.getCard(cardin);
			System.out.println("No"+ cardin +"." + person.playcard);
		} else if (person.type == "pc") {
			System.out.println("相手の残りの手札は");
			System.out.println(person.hund.handList());
			System.out.println(person.name + "がカードを選択");
			pcSelectCard(person);
			person.playcard=person.hund.getCard(cardin);
			
		}
		person.playcard = person.hund.getCard(cardin);
	}

	public void playerSelectCard(Person person) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("No.を入力：");
		cardin = scanner.nextInt();
		if (cardin >= 6) {
			System.out.println("カードは最大で５枚です");
			cardin = scanner.nextInt();
		}
		
		System.out.println("入力されたのは" + cardin);
		person.playcard=person.hund.getCard(cardin);
		
	}

	public void pcSelectCard(Person person) {
		int i =0;
		pcCardin();
		if((person.point<3)||(i >2)) {
			System.out.println(person.name + "は警戒している");
			pcCardin("aaa");
			
			i++;
			
		}
		person.playcard=person.hund.getCard(cardin);
	}

	public int pcCardin() {
		Random randam = new Random();
		cardin = randam.nextInt(5) +1;
		return cardin;
	}
	
	public int pcCardin(String keikai) {
		Random randam = new Random();
		cardin = randam.nextInt(5) + 2;
		return cardin;
	}

	public void trashCard(Person person) {
		person.hund.trashCard(cardin);
	}

	//あとエンペラーサイド作って終わり

}
