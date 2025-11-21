package game;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		NameList namelist = new NameList();
		System.out.println(GameRulu.RuluBook());
		String name = getstartName();
		Scanner scanner = new Scanner(System.in);
		Person player = new Person("player", name, 5, "初期値", "slave", new Hund(), new Table());
		Person pc = new Person("pc", "利根川", 5, "初期値", "emperor", new Hund(), new Table());
		
		namelist.imputName();
		namelist.CharaList();
		pc.name = namelist.characters.get(namelist.chara());
		System.out.println("入力を確認　PlayerName is : " + player.name);

		for (int turn = 1; turn <= 10; turn++) {
			System.out.println("【" + "ターン" + turn + "】");

			if (turn % 2 == 0) {//sideの決定
				player.side = "slave";
				pc.side = "emperor";
			} else {
				player.side = "emperor";
				pc.side = "slave";
			}
			System.out.println("You are : " + player.side + "SIDE:");
			System.out.println("PC  is  :" + pc.side + "SIDE:");
			//初期手札のドロー
			player.hund.handin(player.side);
			pc.hund.handin(pc.side);
			player.hund.countCard();

			while ((player.hund.countCard() >= 1) || (player.point <= 1) || (pc.point <= 1)) {
				if ((pc.hund.getCard(1) == "EMPEROR") && (player.hund.getCard(1) == "Null")||
						(pc.hund.getCard(1) == "Null") && (player.hund.getCard(1) == "SLAVE")) {//SKIP処理
					System.out.println(pc.name + "の勝利が確定しました。ターンをスキップします");
					String config = "lose";
					SetPoint(config, player, pc);
					break;
				}
				if ((player.hund.getCard(1) == "EMPEROR") && (pc.hund.getCard(1) == "Null")||
						(player.hund.getCard(1) == "Null") && (pc.hund.getCard(1) == "SLAVE")) {//SKIP処理
					System.out.println(player.name+"の勝利が確定しました。ターンをスキップします");
					String config = "win";
					SetPoint(config, player, pc);
					break;
				}
				if ((pc.hund.getCard(1) == "Null") && (player.hund.getCard(1) == "Null")) {//SKIP処理
					System.out.println("両者のカードがCITIZENのみになりましたので、ターンをスキップします");
					
					break;
				}
				
				String config = Play(player, pc);

				SetPoint(config, player, pc);

			}

			System.out.println("Play the next Game. Please Enter");
			String nulln = scanner.nextLine();
			System.out.println("\n=======================================" + "\n");
			if (player.point <= 0) {
				System.out.println(player.name + "のポイントがゼロになりました");
				System.out.println("あなたの負け");
				break;
			}
			if (pc.point <= 0) {
				System.out.println(pc.name + "のポイントがゼロになりました");
				System.out.println("あなたの勝利");
				break;
				
			}
			if(player.point<pc.point) {
			System.out.println(pc.name + "の勝ち");
			}
			if(player.point>pc.point) {
				System.out.println(player.name + "の勝ち");
				}
			if(player.point == pc.point) {
				System.out.println("同点");
			}
		}
	}

	public static String Play(Person player, Person pc) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("_____________________________________\n ");
		System.out.println(player.name + " have " + player.point + "point");
		System.out.println(pc.name + "have " + pc.point + "point");
		System.out.println("_____________________________________\n ");
		player.table.playCard(player);
		pc.table.playCard(pc);

		while (player.playcard == "Null") {
			System.out.println("入力されたカードは使用されています");
			player.table.playerSelectCard(player);

		}

		while (pc.playcard == "Null") {
			pc.table.pcSelectCard(pc);
		}

		System.out.println(pc.name + " played card");
		System.out.println("Open the Card. Please Enter");
		System.out.println("_____________________________________");
		String nulln = scanner.nextLine();
		System.out.println("OPEN THE CARD \n");
		System.out.println(player.name + " card is 【" + player.playcard + "】\n      AND ");
		System.out.println(pc.name + " card is 【" + pc.playcard + "】");
		String config = Juge.rulu(player.playcard, pc.playcard);
		System.out.println("You are≪" + config + "≫　!!");
		player.table.trashCard(player);
		pc.table.trashCard(pc);
		return config;

	}

	public static String startName() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("プレイヤーの名前を入力→");
		String name = scanner.nextLine();
		return name;
	}

	public static String getstartName() {
		return startName();
	}

	public static void SetPoint(String config, Person player, Person pc) {
		player.point = player.point + Point(config);
		pc.point = pc.point - Point(config);
		System.out.println("_____________________________________\n ");
		System.out.println(player.name + " have " + player.point + "point");
		System.out.println(pc.name + "have " + pc.point + "point");
		System.out.println("_____________________________________\n ");

	}

	public static int Point(String config) {
		int point = 0;
		switch (config) {

		case "win":
			point++;
			break;
		case "mwin":
			point = +2;
			break;
		case "drow":
			break;
		case "lose":
			point--;
			break;
		case "mlose":
			point = -2;
			break;
		}
		return point;
	}
	
}
