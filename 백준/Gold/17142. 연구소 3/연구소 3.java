import java.util.*;
import java.io.*;

// 0: 빈칸, 1: 벽, 2: 비활성 바이러스
// 바이러스 상태: 활성 / 비활성
// - 초기 모든 바이러스는 '비활성 상태' 
// - 활성 상태 바이러스는 상하좌우 인접한 빈칸에 1초마다 동시에 복제됨 
// 바이러스 M개를 활성 상태로 바꿔 모든 빈 칸에 바이러스를 퍼뜨리는 최소 시간을 산출(2<=M<=10)
public class Main {
	static final int EMPTY = 0, WALL = 1, INACTIVE = 2, ACTIVE = 3;
	static final int INF = Integer.MAX_VALUE;
	static final int[] dr = {0, 0, 1, -1};
	static final int[] dc = {1, -1, 0, 0};
	
	static int[][] map;
	static int N, virusTotal, emptyTotal;
	
	static boolean[] isSelected;
	static ArrayList<int[]> candidates;
	
	public static void main(String[] args) throws IOException {
		candidates = new ArrayList<>();
		emptyTotal = 0;
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken()); // 연구소 크기 
		virusTotal = Integer.parseInt(st.nextToken()); // 바이러스 개수(M)
		
		map = new int[N][N];
		
		for (int i=0; i<N; i++) {
			st = new StringTokenizer(br.readLine());
			
			for (int j=0; j<N; j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
				
				switch (map[i][j]) {
					case INACTIVE:
						candidates.add(new int[] {i, j});
						break;
					case EMPTY:
						emptyTotal++;
						break;
				}
			}
		}
		
		if (emptyTotal == 0) {
			System.out.print(0);
			return;
		}
		
		isSelected = new boolean[candidates.size()];
		
		int ans = setVirus(0, 0);
		System.out.print(ans == INF ? -1 : ans);
	}
	
	// 후보 바이러스 중 M개를 고르는 모든 조합에서 최소 시간을 반환
	private static int setVirus(int setCt, int start) {
		if (setCt == virusTotal) {
			return simulation();
		}
		
		int best = INF;
		for (int k=start; k<candidates.size(); k++) {
			isSelected[k] = true;
			best = Math.min(best, setVirus(setCt+1, k+1));
			isSelected[k] = false; // 백트래킹 
		}
		
		return best;
	}
	
	// 바이러스 시뮬레이션
	private static int simulation() {
		boolean[][] isVisited = new boolean[N][N];
		Queue<int[]> q = new ArrayDeque<>();
		
		for (int i=0; i<candidates.size(); i++) {
			if (!isSelected[i]) continue;
			
			int[] virus = candidates.get(i);
			isVisited[virus[0]][virus[1]] = true;
			q.offer(virus);
		}
		
		int ct = 0; // 채워진 EMPTY 칸 수 
		int step = 0;
		
		while (!q.isEmpty() && ct < emptyTotal) {
			++step;
			// step >= minTime 되면 조기종료 처리도 가능 
			
			int size = q.size();
			
			while (size-- > 0) {
				int[] cur = q.poll();
				
				for (int k=0; k<4; k++) {
					int nr = cur[0] + dr[k];
					int nc = cur[1] + dc[k];
					
					if (nr<0 || nr>=N || nc<0 || nc>=N) continue;
					if (map[nr][nc]==WALL || isVisited[nr][nc]) continue;
					
					isVisited[nr][nc] = true;
					if (map[nr][nc] == EMPTY) ct++;
					q.offer(new int[] {nr, nc});
				}
			}
		}
		
		// 모든 빈칸을 채웠을 시 step 리턴 
		return ct == emptyTotal ? step : INF;
	}
}
