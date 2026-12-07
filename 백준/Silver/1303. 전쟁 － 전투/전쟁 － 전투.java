import java.util.*;
import java.io.*;

public class Main {
	final static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
	final static int[] dr = new int[] {-1, 1, 0, 0};
	final static int[] dc = new int[] {0, 0, -1, 1};
	
	static boolean[][] isVisited, isOurTeam;
	static int N, M;
	
	// 1 <= N,M <= 100
	// 전장 최대 영역 = N*M <= 10^4
	// 최대 위력 = 10^4^2 = 10^8
	// 대각선 인접은 뭉쳤다고 보지 않는다.
	public static void main(String[] args) throws IOException {
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken()); // 전장터의 가로 길이 
		M = Integer.parseInt(st.nextToken()); // 전장터의 세로 길이 
		
		isOurTeam = new boolean[M][N];
		for (int i=0; i<M; i++) {
			String line = br.readLine();
			for (int j=0; j<N; j++) {
				isOurTeam[i][j] = (line.charAt(j) == 'W');
			}
		}
		
		// bfs & counting
		isVisited = new boolean[M][N];
		int[] totalPower = new int[2];
		
		for (int i=0; i<M; i++) {
			for (int j=0; j<N; j++) {
				if (isVisited[i][j]) continue;
				
				int curCt = bfs(i, j);
				totalPower[isOurTeam[i][j] ? 0 : 1] += curCt * curCt;
			}
		}
		
		System.out.printf("%d %d", totalPower[0], totalPower[1]);
	}
	
	private static int bfs(int startR, int startC) {
		Queue<int[]> q = new ArrayDeque<>();
		q.offer(new int[] {startR, startC});
		isVisited[startR][startC] = true;
		int ct = 1; // 인접한 병사 수 
		
		while(!q.isEmpty()) {
			int[] cur = q.poll();
			
			for (int i=0; i<4; i++) {
				int nr = cur[0] + dr[i];
				int nc = cur[1] + dc[i];
				
				if (nr<0 || nr>=M || nc<0 || nc>=N || isVisited[nr][nc] || isOurTeam[nr][nc] != isOurTeam[startR][startC]) continue;
				
				isVisited[nr][nc] = true;
				q.offer(new int[] {nr, nc});
				ct++;
			}
		}
		
		return ct;
	}
}
