import java.util.*;
import java.io.*;

public class Main {
	// 시작방향: 오른쪽, 시계방향 순서로 나열 
	static final int[][] delta = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
	static final int EMPTY = 0, APPLE = 1, SNAKE = 2;
	static final String ROTATION = " D L";
	static int map[][], N;
	static Queue<int[]> dirUpdate;
	
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		N = Integer.parseInt(br.readLine()); // 보드의 크기 
		int K = Integer.parseInt(br.readLine()); // 사과의 개수
		
		map = new int[N][N];
		
		StringTokenizer st;
		for (int i=0; i<K; i++) {
			st = new StringTokenizer(br.readLine());
			map[Integer.parseInt(st.nextToken())-1][Integer.parseInt(st.nextToken())-1] = APPLE;
		}
		
		final int L = Integer.parseInt(br.readLine()); // 뱀 방향 변환 횟수
		
		dirUpdate = new ArrayDeque<>();
		for (int i=0; i<L; i++) {
			st = new StringTokenizer(br.readLine());
			dirUpdate.offer(new int[] {Integer.parseInt(st.nextToken()), ROTATION.indexOf(st.nextToken())});
		}
		
		System.out.print(solution());
	}
	
	private static int solution() {
		Queue<int[]> body = new ArrayDeque<>(); // 앞=꼬리, 뒤=머리
		int r=0, c=0, dir=0;
		body.offer(new int[] {r, c});
		map[0][0] = SNAKE;
		
		int time = 0;
		while (true) {
			time++;
			
			int nr = r + delta[dir][0];
			int nc = c + delta[dir][1];
			
			// 벽 또는 뱀에 부딪힌 경우 
			if (nr<0 || nr>=N || nc<0 || nc>=N || map[nr][nc]==SNAKE) {
				return time;
			}
			
			// 사과가 없으면 꼬리를 줄임 
			if (map[nr][nc] == EMPTY) {
				int[] tail = body.poll();
				map[tail[0]][tail[1]] = EMPTY;
			}
			
			// 머리 이동 
			map[nr][nc] = SNAKE;
			body.offer(new int[] {nr, nc});
			r = nr;
			c = nc;
			
			// 회전 확인 
			if (!dirUpdate.isEmpty() && dirUpdate.peek()[0] == time) {
				dir = (dir + dirUpdate.poll()[1]) % 4;
			}
		}
	}
}
