import java.util.*;
import java.io.*;

// 집 크기: RxC 
// map[r][c] = 해당 칸의 미세먼지 양 
// 확산 당하는 곳: map[][]/5
// 확산 시킨 곳: map[][] - map[][]/5*확산된방향개수
// 윗쪽 공기청정기를 기준으로 반시계방향 이동, 아랫쪽 공기청정기를 기준으로 시계방향 한칸씩 밀려남(공기청정기로 들어가면 정화) 
// T초가 지난 후 남아있는 미세먼지의 양
public class Main {
	static final int AIR = -1;
	static final int[] dr = {0, -1, 0, 1}; // 우, 상, 좌, 하 (공기청정기 순환 순서)
	static final int[] dc = {1, 0, -1, 0}; 
	
	static int R, C, targetT;
	static int air[], map[][];
	
	public static void main(String[] args) throws IOException {
		air = new int[2];
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		R = Integer.parseInt(st.nextToken());
		C = Integer.parseInt(st.nextToken());
		targetT = Integer.parseInt(st.nextToken());
		
		map = new int[R][C];
		
		int airIdx = 0;
		
		for (int i=0; i<R; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j=0; j<C; j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
				
				if (map[i][j] == -1) {
					air[airIdx++] = i;
				}
			}
		}
		
		while (targetT-- > 0) {
			spreadDust();
			circulateAir(air[0], 0, air[0], 1); 	// 윗쪽 공기청정기 
			circulateAir(air[1], air[1], R-1, 3); 	// 아래쪽 공기청정기 
		}
		
		int ans = 0;
		for (int r=0; r<R; r++) {
			for (int c=0; c<C; c++) {
				if (map[r][c]>0) ans += map[r][c];
			}
		}
		
		System.out.print(ans);
	}
	
	private static void spreadDust() {
		int[][] next = new int[R][C];
		
		for (int r=0; r<R; r++) {
			for (int c=0; c<C; c++) {
				if (map[r][c] == AIR) {
					next[r][c] = AIR;
					continue;
				}
				
				int dust = map[r][c] / 5;
				int ct = 0;
				
				for (int d=0; d<4; d++) {
					int nr = r + dr[d];
					int nc = c + dc[d];
					
					if (nr<0 || nr>=R || nc<0 || nc>=C || map[nr][nc] == AIR) continue;
					
					next[nr][nc] += dust; // 유입된 값
					ct++;
				}
				
				next[r][c] += map[r][c] - dust * ct; // 빠져나간 뒤 남은 값 
			}
		}
		
		map = next; // deepCopy 안 되지만 next가 매번 초기화돼서 상관 X
	}
	
	private static void circulateAir(int r, int minR, int maxR, int weight) {
		int c = 1;	// 공기청정기는 항상 c=0에 존재
		int dir = 0;
		int prev = 0;
		
		while (map[r][c] != AIR) {
			int temp = map[r][c];
			map[r][c] = prev;
			prev = temp;
			
			int nr = r + dr[dir];
			int nc = c + dc[dir];
			
			if (nr<minR || nr>maxR || nc<0 || nc>=C) {
				dir = (dir + weight) % 4;
			}
			
			r += dr[dir];
			c += dc[dir];
		}
	}
}
