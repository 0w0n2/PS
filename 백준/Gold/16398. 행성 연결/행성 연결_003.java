import java.util.*;
import java.io.*;

// 최대 행성 연결 비용: (N-1)*C ~= 10^12
// MST 알고리즘 변경: kruskal -> prim 
public class Main {
	static final StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in))); 
	
	public static void main(String[] args) throws IOException {
		int N = readInt();
		
		List<int[]>[] map = new ArrayList[N];
		for (int i=0; i<N; i++) map[i] = new ArrayList<>();
		
		for (int i=0; i<N; i++) {
			for (int j=0; j<N; j++) {
				int w = readInt();
				if (i>=j) continue;
				map[i].add(new int[] {j, w});
				map[j].add(new int[] {i, w});
			}
		}
		
		boolean[] isSelected = new boolean[N];
		isSelected[0] = true;
		
		PriorityQueue<int[]> pq = new PriorityQueue<>((o1, o2) -> Integer.compare(o1[1], o2[1]));
		
		for (int[] edge : map[0]) {
			pq.offer(new int[] {edge[0], edge[1]});
		}
		
		int ct = 1;
		long sum = 0;
		
		while (ct <= N-1) {
			int[] cur = pq.poll();
			
			if (isSelected[cur[0]]) continue;
			isSelected[cur[0]] = true;
			
			for (int[] nextEdge : map[cur[0]]) {
				if (isSelected[nextEdge[0]]) continue;
				pq.offer(new int[] {nextEdge[0], nextEdge[1]});
			}
			
			ct++;
			sum += (long) cur[1];
		}
		
		System.out.print(sum);
	}
	
	static int readInt() throws IOException {
		st.nextToken();
		return (int) st.nval;
	}
}