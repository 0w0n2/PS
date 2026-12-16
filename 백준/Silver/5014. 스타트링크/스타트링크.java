import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int F = Integer.parseInt(st.nextToken());	// 건물 층 수
		int S = Integer.parseInt(st.nextToken());	// 시작 층
		int G = Integer.parseInt(st.nextToken());	// 목표 층
		int U = Integer.parseInt(st.nextToken());	// 상승값
		int D = Integer.parseInt(st.nextToken());	// 다운
		
		int[] dx = new int[] {U, -D};
		
		Queue<int[]> q = new ArrayDeque<>();
		boolean[] isVisited = new boolean[F+1];
		isVisited[S] = true;
		q.offer(new int[] {S, 0});
		
		while (!q.isEmpty()) {
			int[] cur = q.poll();
			
			if (cur[0] == G) {
				System.out.print(cur[1]);
				return;
			}
			
			for (int i=0; i<2; i++) {
				int nx = cur[0] + dx[i];
				if (nx<1 || nx>F || isVisited[nx]) continue;
				isVisited[nx] = true;
				q.offer(new int[] {nx, cur[1]+1});
			}
		}
		
		System.out.print("use the stairs");
	}
}
