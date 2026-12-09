import java.util.*;
import java.io.*;

public class Main {
	private static final int[][] d = {
			{2, 5, 3, 0},	// 동
			{3, 5, 2, 0}, 	// 서 
			{1, 5, 4, 0}, 	// 북 
			{4, 5, 1, 0}, 	// 남
	};
	
	private static final int[] dr = {0, 0, -1, 1}; // 동서남북
	private static final int[] dc = {1, -1, 0, 0};
	
	static int map[][], dice[], TOP=0, BOTTOM=5;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int R = Integer.parseInt(st.nextToken());	// 가로의 길이
		int C = Integer.parseInt(st.nextToken());	// 세로의 길이
		
		// 초기 주사위 위치
		int curR = Integer.parseInt(st.nextToken());
		int curC = Integer.parseInt(st.nextToken());
		
		int K = Integer.parseInt(st.nextToken());	// 명령의 개수 
		
		map = new int[R][C];
		
		for (int i=0; i<R; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j=0; j<C; j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		dice = new int[6];
		
		// 명령 시작 
		StringBuilder sb = new StringBuilder();
		
		st = new StringTokenizer(br.readLine());
		
		for(int i=0; i<K; i++) {
			int dir = Integer.parseInt(st.nextToken()) - 1;
			
			int nr = curR + dr[dir];
			int nc = curC + dc[dir];
			
			if (nr<0 || nr>=R || nc<0 || nc>=C) continue;
			
			sb.append(move(dir, nr, nc)).append("\n");
			
			curR = nr;
			curC = nc;
		}
		
		System.out.print(sb.toString().trim());
	}
	
	private static int move(int dir, int r, int c) {
		int prev = dice[TOP];
		
		for (int i=0; i<4; i++) {
			int temp = dice[d[dir][i]];
			dice[d[dir][i]] = prev;
			prev = temp;
		}
		
		if (map[r][c] == 0) {
			map[r][c] = dice[BOTTOM];
		} else {
			dice[BOTTOM] = map[r][c];
			map[r][c] = 0;
		}
		
		return dice[TOP];
	}
}
