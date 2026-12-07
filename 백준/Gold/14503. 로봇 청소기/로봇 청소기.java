import java.util.*;
import java.io.*;

/*
 * NxM 격자, 각각의 칸은 벽 또는 빈칸(청소되지 않은 상태) 
 */
public class Main {
	// 0:북, 1:동, 2:남, 3:서
	static final int[] dr = {-1, 0, 1, 0};
	static final int[] dc = {0, 1, 0, -1};
	
	static int N, M, map[][];
	static final int EMPTY = 0, WALL = 1, CLEAN = 2;
	
	static final StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
	
	public static void main(String[] args) throws IOException {
		N = readInt(); // r 최대 사이즈 
		M = readInt(); // c 최대 사이즈 
		
		int startR = readInt();
		int startC = readInt();
		int startDir = readInt();
		
		map = new int[N][M];
		
		for (int i=0; i<N; i++) {
			for (int j=0; j<M; j++) {
				map[i][j] = readInt();
			}
		}
		
		System.out.println(solution(startR, startC, startDir));
	}
	
	// 로봇 청소기가 작동을 시작한 후 작동을 멈출 때까지 청소하는 칸 개수 return
	private static int solution(int r, int c, int dir) {
		int ct = 0;
		
		Loop:
		while (true) {
			if (map[r][c] == EMPTY) {
				map[r][c] = CLEAN;
				ct++;
			}
			
			int nr, nc;
			
			// 반시계로 최대 4번 돌며, 앞이 청소 안 된 빈칸이면 바로 전진 
			for (int k=0; k<4; k++) {
				dir = (dir + 3) % 4;
				
				nr = r + dr[dir];
				nc = c + dc[dir];
				
				if (canGo(nr, nc) && map[nr][nc]==EMPTY) {
					r = nr;
					c = nc;
					continue Loop;
				}
			}
			
			// 4방향 모두 빈 칸 없음 -> 후진 시도, 벽이면 종료 
			nr = r - dr[dir];
			nc = c - dc[dir];
			
			if (!canGo(nr, nc)) {
				return ct;	// 후진 불가능 시 작동 중단 
			}
			
			r = nr;
			c = nc;
		}
	}
	
	static boolean canGo(int r, int c) {
		return 0<=r && r<N && 0<=c && c<M && map[r][c]!=WALL;
	}
	
	static int readInt() throws IOException {
		st.nextToken();
		return (int) st.nval;
	}
}
