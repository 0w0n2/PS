import java.util.*;
import java.io.*;

public class Main {
	static int N, M;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		int R = Integer.parseInt(st.nextToken());
		
		int[][] map = new int[N][M];
		for (int i=0; i<N; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j=0; j<M; j++) map[i][j] = Integer.parseInt(st.nextToken());
		}
		
		st = new StringTokenizer(br.readLine());
		for (int i=0; i<R; i++) {
			switch (Integer.parseInt(st.nextToken())) {
				case 1:
					map = reverse(map, true);	// 상하반전
					break;
				case 2:
					map = reverse(map, false);	// 좌우반전
					break;
				case 3:
					map = rotateRight(map);		// 오른쪽 90도 
					break;
				case 4:
					map = rotateLeft(map);		// 왼쪽 90도
					break;
				case 5:
					map = shiftRight(map);		// 4분할 오른쪽 회전 
					break;
				case 6:
					map = shiftLeft(map);		// 4분할 왼쪽 회전 
					break;
			}
		}
		
		StringBuilder sb = new StringBuilder();
		for (int[] m : map) {
			for (int v : m) sb.append(v).append(' ');
			sb.append("\n");
		}
		
		System.out.print(sb.toString().trim());
	}
	
	private static void swap() {
		int temp = N;
		N = M;
		M = temp;
	}
	
	// 오른쪽으로 90도 회전
	private static int[][] rotateRight(int[][] map) {
		int[][] nm = new int[M][N];
		
		for (int i=0; i<M; i++) {
			for (int j=0; j<N; j++) {
				nm[i][j] = map[N-1-j][i];
			}
		}
		
		swap();
		
		return nm;
	}
	
	// 왼쪽으로 90도 회전
	private static int[][] rotateLeft(int[][] map) {
		int[][] nm = new int[M][N];
		
		for (int i=0; i<M; i++) {
			for (int j=0; j<N; j++) {
				nm[i][j] = map[j][M-1-i];
			}
		}
		
		swap();
		
		return nm;
	}
	
	// 상하, 좌우 반전
	private static int[][] reverse(int[][] map, boolean isUpDown) {
		int[][] nm = new int[N][M];
		
		for (int i=0; i<N; i++) {
			for (int j=0; j<M; j++) {
				if (isUpDown) {
					nm[i][j] = map[N-1-i][j];	// 상하반전 
				} else {
					nm[i][j] = map[i][M-1-j];	// 좌우반전
				}
			}
		}
		
		return nm;
	}
	
	// 시계방향 4분할 회전 (1->2, 2->3, 3->4, 4->1)
	private static int[][] shiftRight(int[][] map) {
		int[][] nm = new int[N][M];
		
		int h = N/2, w = M/2;
		for (int i=0; i<h; i++) {
			for (int j=0; j<w; j++) {
				nm[i][j+w] = map[i][j]; 	// 1->2
				nm[i+h][j+w] = map[i][j+w];	// 2->3
				nm[i+h][j] = map[i+h][j+w];	// 3->4
				nm[i][j] = map[i+h][j];		// 4->1;
			}
		}
		
		return nm;
	}
	
	// 시계방향 4분할 회전 (1->2, 2->3, 3->4, 4->1)
	private static int[][] shiftLeft(int[][] map) {
		int[][] nm = new int[N][M];
		
		int h = N/2, w = M/2;
		for (int i=0; i<h; i++) {
			for (int j=0; j<w; j++) {
				nm[i+h][j] = map[i][j]; 	// 1->4
				nm[i+h][j+w] = map[i+h][j];	// 4->3
				nm[i][j+w] = map[i+h][j+w];	// 3->2
				nm[i][j] = map[i][j+w];		// 2->1;
			}
		}
		
		return nm;
	}
}
