import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int T = Integer.parseInt(br.readLine());
		
		StringBuilder sb = new StringBuilder();
		for (int t=0; t<T; t++) {
			int K = Integer.parseInt(br.readLine()); // 연산 개수
			
			PriorityQueue<Integer> large = new PriorityQueue<>(Collections.reverseOrder());
			PriorityQueue<Integer> small = new PriorityQueue<>();
			
			HashMap<Integer, Integer> cnt = new HashMap<>();	// 숫자 별 살아있는 개수
			
			for (int k=0; k<K; k++) {
				StringTokenizer st = new StringTokenizer(br.readLine());
				
				String cmd = st.nextToken();
				int n = Integer.parseInt(st.nextToken());
				
				if (cmd.equals("I")) {
					large.add(n);
					small.add(n);
					cnt.put(n, cnt.getOrDefault(n, 0) + 1);
				} else {
					PriorityQueue<Integer> pq = (n==1) ? large : small;
					clean(pq, cnt);
					if (pq.isEmpty()) continue;
					int v = pq.poll();
					cnt.put(v, cnt.get(v)-1);
				}
			}
			
			clean(large, cnt);
			clean(small, cnt);
			sb.append(large.isEmpty() ? "EMPTY" : String.format("%d %d", large.peek(), small.peek())).append("\n");
		}
		
		System.out.print(sb.toString().trim());
	}
	
	static void clean(PriorityQueue<Integer> pq, Map<Integer, Integer> cnt) {
		while (!pq.isEmpty() && cnt.getOrDefault(pq.peek(), 0) == 0) {
			pq.poll();
		}
	}
}
