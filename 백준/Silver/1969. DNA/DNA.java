import java.util.*;
import java.io.*;

public class Main {
	/*
	 * AGCAT
	 * GGAAT
	 */
	static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static final String BASE = "ACGT";
	
	public static void main(String[] args) throws IOException {
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken()); // DNA 수	0~1_000
		int M = Integer.parseInt(st.nextToken()); // 문자열 길이 0~50
		
		char[][] dna = new char[N][];
		for (int i=0; i<N; i++) dna[i] = br.readLine().toCharArray();
		
		StringBuilder sb = new StringBuilder();
		int sum = 0;
		
		for (int c=0; c<M; c++) {
			int[] ct = new int[4];
			for (int r=0; r<N; r++) {
				ct[BASE.indexOf(dna[r][c])]++;
			}
			
			int maxIdx = 0;
			for (int k=1; k<4; k++) {
				if (ct[k] > ct[maxIdx]) maxIdx = k;
			}
			
			sb.append(BASE.charAt(maxIdx));
			sum += (N - ct[maxIdx]);
		}
		
		sb.append("\n").append(sum);
		System.out.print(sb);
	}
}
