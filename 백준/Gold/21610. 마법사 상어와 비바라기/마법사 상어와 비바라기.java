import java.util.*;
import java.io.*;

/*
 * 마법사 상어의 스킬
 * - 파이어볼
 * - 토네이도 
 * - 파이어스톰 
 * - 물복사버그 
 * - 비바라기: 하늘에 비구름을 만듦. 
 *
 * 1번 행과 N번 행 / 1번 열과 N번 열이 서로 연결 됨: (N+1)%N
 */
public class Main {
	static int[][] water; // 바구니 별 저장된 물 

	static final int[] dr = { 0, -1, -1, -1,  0,  1,  1,  1};
	static final int[] dc = {-1, -1,  0,  1,  1,  1,  0, -1};
	
	static final StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
	
	public static void main(String[] args) throws IOException {
		int N = readInt();
		int M = readInt();
		
		water = new int[N][N];
		
		for (int i=0; i<N; i++) {
			for (int j=0; j<N; j++) {
				water[i][j] = readInt();
			}
		}
		
		Queue<int[]> clouds = new ArrayDeque<>(); // 구름 
		Queue<int[]> rained = new ArrayDeque<>(); // 비가 내린 구역 
		
		// 초기 구름 
		clouds.offer(new int[] {N-1, 0});
		clouds.offer(new int[] {N-1, 1});
		clouds.offer(new int[] {N-2, 0});
		clouds.offer(new int[] {N-2, 1});
		
		
		// 이동 정보: {d, s} 방향, 거리 
		while (M-- >0) {
			int d = readInt()-1;
			int s = readInt()%N;
			
			boolean[][] wasRained = new boolean[N][N]; // 이번 턴에 비가 내린(구름이 사라진) 위치 
			
			// 구름 이동 
			while (!clouds.isEmpty()) {
				int[] cloud = clouds.poll();
				
				int nr = (cloud[0] + dr[d] * s + N) % N; // +N -> 음수 나머지 방
				int nc = (cloud[1] + dc[d] * s + N) % N;
				
				water[nr][nc]++;
				wasRained[nr][nc] = true;
				rained.offer(new int[] {nr, nc});
			}
			
			// 물 복사 버그 마법 
			while (!rained.isEmpty()) {
				int[] rain = rained.poll();
				
				int ct = 0;
				
				for (int k=1; k<8; k+=2) {
					int nr = rain[0] + dr[k];
					int nc = rain[1] + dc[k];
					
					if (nr<0 || nr>=N || nc<0 || nc>=N || water[nr][nc] == 0) continue;
					
					ct ++;
				}
				
				water[rain[0]][rain[1]] += ct;
			}
			
			// 저장된 물의 양이 2 이상인 칸에 구름 생성, 물 -= 2 
			for (int i=0; i<N; i++) {
				for (int j=0; j<N; j++) {
					if (water[i][j] < 2 || wasRained[i][j]) continue;
					
					water[i][j] -= 2;
					clouds.offer(new int[] {i, j});
				}
			}
		}
		
		int res = 0;
		for (int i=0; i<N; i++) {
			for (int j=0; j<N; j++) {
				res += water[i][j];
			}
		}
		
		System.out.print(res);
	}

	
	static int readInt() throws IOException {
		st.nextToken();
		return (int) st.nval;
	}
}