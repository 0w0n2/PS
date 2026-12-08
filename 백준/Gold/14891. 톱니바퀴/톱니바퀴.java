import java.util.*;
import java.io.*;

// 맞닿았을 때 반대극이면 움직이고, 같으면 상대가 움직여도 고정 
// 점수: N극이면 0, S극이면 2^(K-1)
// 1: 시계방향 회전, -1: 반시계방향 회전
// 12시 방향부터 시계방향 순서대로 톱니바퀴의 상태가 주어짐
// - 왼쪽기어(i) [2]톱니와 오른쪽기어(i+1) [6]톱니가 서로 맞물린다.
public class Main {
	final static int MAX_LEN = 8, GEAR_CT = 4, N = 0, S = 1, LEFT = -1, RIGHT = 1; // 기어별 톱니 수, 기어 개수  
	
	static int[][] gears;
	
	public static void main(String[] args) throws IOException {
		gears = new int[GEAR_CT][MAX_LEN];
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		for (int i=0; i<GEAR_CT; i++) {
			String line = br.readLine();
			
			for (int j=0; j<MAX_LEN; j++) {
				gears[i][j] = line.charAt(j) - '0';
			}
		}
		
		int K = Integer.parseInt(br.readLine());
		
		for (int k=0; k<K; k++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			int idx = Integer.parseInt(st.nextToken());
			int dir = Integer.parseInt(st.nextToken()); // 1: 시계, -1: 반시계
			
			simulation(idx-1, dir, 0);
		}
		
		int ans = 0;
		for (int i=0; i<GEAR_CT; i++) {
			if (gears[i][0] == 1) ans += (1 << i); // 2^i
		}
		
		System.out.print(ans);
	}
	
	// 기어 1개의 회전 
	private static int[] rotate(int dir, int[] origin) {
		int[] rotated = new int[MAX_LEN];
		
		for (int i=0; i<MAX_LEN; i++) {
			int ni = (i + dir + MAX_LEN) % MAX_LEN; // +MAX_LEN은 음수방지용 
			rotated[ni] = origin[i];
		}
		
		return rotated;
	}
	
	private static void simulation(int idx, int dir, int flag) {
		// 왼쪽 방향 전파
		if (flag!=RIGHT && 0<idx && gears[idx][6] != gears[idx-1][2]) {
			simulation(idx-1, -dir, LEFT); // 반대방향 회전 
		}
		
		// 오른쪽 방향 전파 
		if (flag!=LEFT && idx<GEAR_CT-1 && gears[idx][2] != gears[idx+1][6]) {
			simulation(idx+1, -dir, RIGHT);
		}
		
		// 회전
		gears[idx] = rotate(dir, gears[idx]);
	}
}
