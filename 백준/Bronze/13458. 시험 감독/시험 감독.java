import java.util.*;
import java.io.*;

public class Main {
	private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
	public static void main(String[] args) throws IOException {
		final int N = Integer.parseInt(br.readLine());
		
		int[] candidates = new int[N];
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i=0; i<N; i++) {
			candidates[i] = Integer.parseInt(st.nextToken());
		}
		
		st = new StringTokenizer(br.readLine());
		final int B = Integer.parseInt(st.nextToken());
		final int C = Integer.parseInt(st.nextToken());
		
		long totalCt = N;
		for (int i=0; i<N; i++) {
			if (candidates[i] <= B) continue;
			
			totalCt += (long) Math.ceil((double) (candidates[i]-B) / C);
		}
		
		System.out.print(totalCt);
	}
}
