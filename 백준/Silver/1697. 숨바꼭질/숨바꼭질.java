import java.util.*;
import java.io.*;

public class Main {
	/**
	 * 점 N에서 K로 이동하는 최단 시간 리턴 
	 * 
	 * - 이동방법
	 * 1. 이동: -1 또는 +1 이동 
	 * 2. 순간이동: 2*X (X: 현재 위치)
	 */
	static final StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
	static final int MAX_LENGTH = 100_000;
	static int N;
	static boolean[] isVisited;
	static Queue<Integer> q;
	
	public static void main(String[] args) throws IOException {
		N = readInt();
		int K = readInt();
		
		q = new ArrayDeque<>();
		q.offer(N);
		
		isVisited = new boolean[MAX_LENGTH+1];
		isVisited[N] = true;
		
		int step = 0;
		while (!q.isEmpty()) {
			int curSize = q.size();
			while (curSize-- > 0) {
				int x = q.poll();
				
				if (x==K) {
					System.out.print(step);
					return;
				}
				
				// 양 옆 이동
				move(x-1);
				move(x+1);
				move(x*2);
			}
			
			step++;
		}
	}
	
	private static void move(int nx) {
		if (nx<0 || nx > MAX_LENGTH || isVisited[nx]) return;
		
		isVisited[nx] = true;
		q.offer(nx);
	}
	
	static int readInt() throws IOException{
		st.nextToken();
		return (int) st.nval;
	}
}