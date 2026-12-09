import java.util.*;
import java.io.*;

public class Main {
	static final int[] dr = {-1, 0, 1, 0};	// 상, 우, 하, 좌 
	static final int[] dc = {0, 1, 0, -1};
	
	// 카메라별 기본 동작 
	static final int[][] dirs = {
			{0},	 
			{0, 2}, 
			{0, 1},
			{0, 1, 2},
			{0, 1, 2, 3}
	};
	
	static int R, C, minArea = Integer.MAX_VALUE;
	static ArrayList<int[]> cctv = new ArrayList<>();
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		R = Integer.parseInt(st.nextToken());
		C = Integer.parseInt(st.nextToken());
		
		int[][] map = new int[R][C];
		
		for (int i=0; i<R; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j=0; j<C; j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
				if (0 < map[i][j] && map[i][j] < 6) cctv.add(new int[] {i, j});
			}
		}
		
		combination(0, map);
		System.out.print(minArea);
	}
	
	// CCTV별 방향 선택
	private static void combination(int idx, int[][] map) {
		if (idx == cctv.size()) {
			int ct = 0;
			
			for (int[] m : map) {
				for (int v : m) {
					if (v==0) {
						ct++;
						
						if (ct > minArea) return;
					}
				}
			}
			
			minArea = Math.min(minArea, ct);
			return;
		}
		
		int r = cctv.get(idx)[0];
		int c = cctv.get(idx)[1];
		
		if (map[r][c] == 5) {
			combination(idx+1, multi(r, c, map, 0));
		} else if (map[r][c] == 2) {
			combination(idx+1, multi(r, c, map, 0));
			combination(idx+1, multi(r, c, map, 1));
		} else {
			for (int t=0; t<4; t++) {
				combination(idx+1, multi(r, c, map, t));
			}
		}
	}
	
	// 여러 방향으로...
	private static int[][] multi(int cctvR, int cctvC, int[][] map, int t) {
		int[][] nm = new int[R][C];
		
		for (int i=0; i<R; i++) {
			for (int j=0; j<C; j++) {
				nm[i][j] = map[i][j];
			}
		}
		
		for (int d : dirs[map[cctvR][cctvC]-1]) {
			int r = cctvR;
			int c = cctvC; 
			
			int nd = (d+t) % 4;
			
			// CCTV(r,c)가 k 방향으로 감시하는 연산 
			while (true) {
				int nr = r + dr[nd];
				int nc = c + dc[nd];
				
				if (nr<0 || nr>=R || nc<0 || nc>=C || map[nr][nc]==6) break;
				
				if (nm[nr][nc] == 0) {
					nm[nr][nc] = -1;
				}
				
				r = nr;
				c = nc;
			}
		}
		
		return nm;
	}
}
