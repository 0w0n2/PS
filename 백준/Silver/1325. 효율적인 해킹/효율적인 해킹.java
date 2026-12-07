import java.util.*;
import java.io.*;

public class Main {
	static final StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
	static int N, M, vId, visit[];
	static final ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
	
	public static void main(String[] args) throws IOException {
		N = readInt(); // 컴퓨터 개수 
		M = readInt(); // 신뢰관계 수  
		
		// 방문배열 
		vId = 0;
		visit = new int[N];
		
		for (int i=0; i<N; i++) {
			graph.add(new ArrayList<>());
		}
		
		for (int i=0; i<M; i++) {
			// a->b를 신뢰함으로 b->a 역방향으로 연결 
			int a = readInt()-1;
			int b = readInt()-1;
			
			graph.get(b).add(a);
		}
		
		int maxCt = Integer.MIN_VALUE;
		int[] ct = new int[N];
		
		for (int i=0; i<N; i++) {
			ct[i] = bfs(i);
			maxCt = Math.max(maxCt, ct[i]);
		}
		
		StringBuilder sb = new StringBuilder();
		for (int i=0; i<N; i++) {
			if (ct[i] == maxCt) sb.append(i+1).append(' ');
		}
		
		System.out.print(sb.toString().trim());
	}
	
	static int bfs(int start) {
		Queue<Integer> q = new ArrayDeque<>();
		int ct = 1;
		
		visit[start] = ++vId;
		q.offer(start);
		
		
		while (!q.isEmpty()) {
			int cur = q.poll();
			
			for (int nextNode : graph.get(cur)) {
				if (visit[nextNode] == vId) continue;
				
				visit[nextNode] = vId;
				q.offer(nextNode);
				ct++;
			}
		}
		
		return ct;
	}
	
	static int readInt() throws IOException {
		st.nextToken();
		return (int) st.nval;
	}
} 
