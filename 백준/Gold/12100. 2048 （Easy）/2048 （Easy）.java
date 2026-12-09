import java.util.*;
import java.io.*;

// 같은 값을 갖는 두 블록이 충돌하면 하나로 합쳐진다.
// 한 번의 이동에서 이미 합쳐진 블록은 또 다른 블록과 다시 합쳐질 수 없다.
// 똑같은 수가 세 개 있는 경우에는 이동하려고 하는 쪽의 칸이 먼저 합쳐진다. (위로 이동시키면 위쪽에 있는 블록 우선)
public class Main {
	static int N, maxValue = Integer.MIN_VALUE;
	
	static final int[] dr = {0, 0, -1, 1}; // 좌, 우, 상, 하 
	static final int[] dc = {-1, 1, 0, 0};
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		N = Integer.parseInt(br.readLine());
		int[][] board = new int[N][N];
		
		for (int i=0; i<N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			for (int j=0; j<N; j++) {
				board[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		combination(0, board);
		System.out.print(maxValue);
	}
	
	// 5번 이동 방식 선택
	private static void combination(int depth, int[][] board) {
		if (depth == 5) {
			for (int[] row : board) {
				for (int v : row) maxValue = Math.max(maxValue, v);  
			}
			
			return;
		}
		
		for (int i=0; i<4; i++) {
			combination(depth+1, move(i, board));
		}
	}
	
	// 좌측 이동 기준 움직임 연산 
	private static int[][] move(int dir, int[][] board) {
		int[][] nb = new int[N][N];
		
		for (int r=0; r<N; r++) {
			int prev = 0;	// 직전 값 
			int idx = 0;
			int[] line = new int[N];
			
			for (int c=0; c<N; c++) {
				int[] p = getRealPosition(dir, r, c);
				
				int v = board[p[0]][p[1]];
				
				if(v == 0) continue;	// 사이에 0이 있으면 밀림
				
				if (v == prev) {
					line[idx-1] *= 2;		// 합치기 
					prev = 0;
				} else {
					line[idx++] = prev = v;	// 왼쪽으로 밀기 
				}
			}

			// 갱신 
			for (int c=0; c<N; c++) {
				int[] p = getRealPosition(dir, r, c);
				nb[p[0]][p[1]] = line[c];
			}
		}
		
		return nb;
	}
	
	// dir 별 map[r][c]의 실제 위치 
	private static int[] getRealPosition(int dir, int r, int c) {
		switch (dir) {
			case 0:		// 좌 
				return new int[] {r, c};
			case 1: 	// 우 
				return new int[] {r, N-1-c};	// 좌우반전 
			case 2: 	// 상 
				return new int[] {c, r};		// 90도 회전
			default: 	// 하
				return new int[] {N-1-c, r};	// 행 반대
		}
	}
}