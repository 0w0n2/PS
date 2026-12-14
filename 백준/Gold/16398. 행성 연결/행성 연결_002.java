import java.util.*;
import java.io.*;

// 최대 행성 연결 비용: (N-1)*C ~= 10^12
public class Main {
	static final StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
	static int[] par;
	
	public static void main(String[] args) throws IOException {
		int N = readInt();
		ArrayList<int[]> edges = new ArrayList<>();
		
		for (int i=0; i<N; i++) {
			for (int j=0; j<N; j++) {
				int v = readInt();
				if (i>=j) continue;
				edges.add(new int[] {i, j, v});
			}
		}
		
		Collections.sort(edges, (o1, o2) -> Integer.compare(o1[2], o2[2]));
		
		par = new int[N];
		Arrays.fill(par, -1);
		
		long sum = 0;
		int ct = 0;
		for (int[] e : edges) {
			if (find(e[0]) != find(e[1])) {
				merge(e[0], e[1]);
				sum += (long) e[2];
				ct++;
			}
			
			if (ct == N-1) break;
		}
		
		System.out.print(sum);
	}
	
	static int find(int x) {
		if (par[x] == -1) {
			return x;
		}
		
		return par[x] = find(par[x]);
	}
	
	static void merge(int a, int b) {
		a = find(a);
		b = find(b);
		
		if (a==b) return;
		
		par[b] = a;
	}
	
	static int readInt() throws IOException {
		st.nextToken();
		return (int) st.nval;
	}
}
