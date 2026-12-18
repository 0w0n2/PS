import java.util.*;
import java.io.*;

public class Main {
	private static final StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
	private static List<List<Integer>> edge;
	private static int n;
	
	// 1~N번의 학번, 1: 상근
	public static void main(String[] args) throws IOException {
		n = readInt();	// 인원 수
		int m = readInt();	// 간선 수
		
		edge = new ArrayList<>();
		for (int i=0; i<=n; i++) edge.add(new ArrayList<>());
		
		for (int i=0; i<m; i++) {
			int a = readInt();
			int b = readInt();
			edge.get(a).add(b);
			edge.get(b).add(a);
		}
		
		System.out.print(solution());
	}
	
	private static int solution() {
		Queue<Integer> q = new ArrayDeque<>();
		boolean[] isVisited = new boolean[n+1];
		isVisited[1] = true;
		q.offer(1);
		
		// 자신의 친구와 친구만 초대
		int ct = 0;
		for (int d=0; d<2 && !q.isEmpty(); d++) {
			int size = q.size();
			
			while (size-- > 0) {
				int c = q.poll();
				
				for (int nn : edge.get(c)) {
					if (isVisited[nn]) continue;
					isVisited[nn] = true;
					q.offer(nn);
					ct++;
				}
			}
		}
		
		return ct;
	}
	
	private static int readInt() throws IOException {
		st.nextToken();
		return (int) st.nval;
	}
}
