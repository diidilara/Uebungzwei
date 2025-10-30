package p3;

public class P3_main {

	public static void main(String[] args) {

		int i = 9;
		int j = 2;
		int k = 3;

		if (i < j) {
			System.out.println("A");	
		}
		if (i < k) {
			System.out.println("B");
		}

		if (j < k) {
			System.out.println("C");
		}
	}
}
// 1 2 3 -> ABC
// 3 2 1 oder 1 1 1 -> nichts
// 1 2 1 -> A
// 2 1 2 -> C
// 1 3 2 -> AB
// 1 1 2 -> BC

// B & AC nicht moeglich
