
/**
 * 콘솔에 다이아몬드 만들기
 */
 
public class JavaLogic01 {
	public static void main(String... args) {

		// input and initialize variables
		final int input = 10;
		int turningPoint = 1;
		int space = input - 1;
		int star = 1;
		int total = input * 2 - 1;

		while (total-- > 0) {
			print(space, "space");
			print(star, "star");
			
			space -= 1 * turningPoint;
			star += 2 * turningPoint;

			if (total == input)
				turningPoint = -turningPoint;
			System.out.println();
		}
	}

	private static void print(int count, String name) {
		char item = name.startsWith("star") ? '*' : ' ';
		while (count-- > 0)
			System.out.print(item);
	}
}