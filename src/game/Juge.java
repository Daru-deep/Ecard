package game;

public class Juge {

	public static String rulu(String user,String pc) {
		
		if ((user == "EMPEROR" && pc == "CITYZEN") || (user == "CITYZEN" && pc =="SLAVE")){
			return "win";
		} else if (user == pc){
			return "draw";
		} else if(user == "EMPEROR" && pc =="SLAVE"){
			return "mlose";
		} else if (user == "SLAVE" && pc == "EMPEROR"){
			return "mwin";
		} else {
			return "lose";
	}
	}
}
