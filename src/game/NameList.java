package game;

import java.util.HashMap;
import java.util.Scanner;

public class NameList {
	
	HashMap<Integer, String> characters = new HashMap<>();

	public  void imputName() {
		characters.put(1, "利根川");
		characters.put(2, "三好");
		characters.put(3, "社長");

	}

	public  int chara() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("キャラクターを選択");
		
		int in = scanner.nextInt();
		return in;
	}

	public  void CharaList() {
		System.out.println("キャラを選択");
		for(int i = 1; i <= characters.size();i++) {
		System.out.println(i + characters.get(i));
		}
	}
}
