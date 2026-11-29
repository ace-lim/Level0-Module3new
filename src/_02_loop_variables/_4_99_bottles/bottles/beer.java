package _02_loop_variables._4_99_bottles.bottles;

public class beer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i;
		for (i=99; i>1; i--) {
			int ai=i-1;
			System.out.println(i +" bottles of beer on the wall, "+i+" bottles of beer.\n "+ "take one down, pass it around, "+ai+" bottles of beer on the wall." );
		if (i==2) {
			System.out.println("1 bottle of beer on the wall, 1 bottle of beer.\n" + 
					"Take one down and pass it around, no more bottles of beer on the wall.\n" + 
					"No more bottles of beer on the wall, no more bottles of beer.\n" + 
					"Go to the store and buy some more, 99 bottles of beer on the wall."); 
		}


		}
	}
}