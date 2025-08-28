package question9;

public class TEST {
	public static void main(String[] args) {
		int[][] arr = new int[3][4] ;
		
		int sum =0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				int a =(int)(Math.random()*10);
				System.out.print(a+"  ");
				sum+=a;
			}
			System.out.println();
		}
		System.out.println("합은 "+sum);
	}
}
