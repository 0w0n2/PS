import java.io.*;

public class Main {
	final static int ALPHA_IDX = 26;
	final static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
	public static void main(String[] args) throws IOException{
		int[] da = new int[ALPHA_IDX];
		
		for (char c : br.readLine().toUpperCase().toCharArray()) {
			da[c-'A']++;
		}
		
		int maxValue = -1;
		char answer = '?';
		
		for (int i=0; i<ALPHA_IDX; i++) {
			if (da[i] > maxValue) {
				maxValue = da[i];
				answer = (char) ('A'+i);
			} else if (da[i] == maxValue) {
				answer = '?';
			}
		}
		
		System.out.print(answer);
	}
}
