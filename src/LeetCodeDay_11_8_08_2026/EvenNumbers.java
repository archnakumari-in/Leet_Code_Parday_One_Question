package LeetCodeDay_11_8_08_2026;

public class EvenNumbers {
	public static void main(String[] args) {
		
		int[] number= {1,2,3,4,5,6,7,8,9,10};
		for(int i=0;i<number.length;i++) {
			if(number[i]%2==0) {
				System.out.println(number[i]);
			}
		}
	}

}
