import java.util.*;
import java.io.*;

public class Main {
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		int[] belt = new int[N*2];
		boolean[] onRobot = new boolean[N*2];
		
		st = new StringTokenizer(br.readLine());
		for (int i=0; i<N*2; i++) {
			belt[i] = Integer.parseInt(st.nextToken());
		}
		
		int step = 0;
		int ct = 0;	// 내구도가 0인 칸의 수 
		
		while (ct < K) {
			step++;
			
			// 한 칸 이동
			int prevB = belt[N*2-1];
			boolean prevR = onRobot[N*2-1];
			
			for (int i=0; i<2*N; i++) {
				int tempB = belt[i];
				belt[i] = prevB;
				prevB = tempB;
				
				boolean tempR = onRobot[i];
				onRobot[i] = prevR;
				prevR = tempR;
			}
			
			onRobot[N-1] = false;
			
			// 로봇을 한 칸씩 이동
			for (int i=N-2; i>=0; i--) {
				if (onRobot[i] && !onRobot[i+1] && belt[i+1]>0) {
					onRobot[i] = false;
					onRobot[i+1] = true;
					
					if (--belt[i+1] == 0) ct++;
				}
			}
			
			onRobot[N-1] = false;
			
			// 로봇을 올림
			if (belt[0] > 0 && !onRobot[0]) {
				onRobot[0] = true;
				if (--belt[0] == 0) ct++;
			}
		}
		
		System.out.print(step);
	}
}
