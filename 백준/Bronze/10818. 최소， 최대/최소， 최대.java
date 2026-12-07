import java.util.*;
import java.io.*;

public class Main {
	
	private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
	// 1<=N<=1_000_000
	public static void main(String[] args) throws IOException {
		int N = Integer.parseInt(br.readLine());
		int minValue = Integer.MAX_VALUE;
		int maxValue = Integer.MIN_VALUE;
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i=0; i<N; i++) {
			int c = Integer.parseInt(st.nextToken());
			minValue = Math.min(minValue, c);
			maxValue = Math.max(maxValue, c);
		}
		
		System.out.printf("%d %d", minValue, maxValue);
	}
}
