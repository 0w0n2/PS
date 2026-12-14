import java.util.*;
import java.io.*;

// 최대 행성 연결 비용: (N-1)*C ~= 10^12
// MST 알고리즘 변경: kruskal -> prim 
public class Main {
	static final StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in))); 
	
	public static void main(String[] args) throws IOException {
		int N = readInt();
		
		int[][] map = new int[N][N];
		
		for (int i=0; i<N; i++) {
			for (int j=0; j<N; j++) {
				map[i][j] = readInt();
			}
		}
		
		boolean[] isSelected = new boolean[N];
		int[] dist = new int[N];	// 각 정점이 트리에 연결되는 데 드는 최소 비용
		Arrays.fill(dist, Integer.MAX_VALUE);
		dist[0] = 0;
		
		long sum = 0;

		for (int k=0; k<N; k++) {
			// 트리에 안 들어간 정점 중 dist가 가장 작은 정점 찾기 
			int cur = -1;
			for (int i=0; i<N; i++) {
				if (isSelected[i]) continue;
				if (cur==-1 || dist[i]<dist[cur]) cur = i;
			}
			
			// 트리에 넣고 비용을 더함
			isSelected[cur] = true;
			sum += dist[cur];
			
			// cur에서 나가는 간선으로 나머지 dist 갱신
			for (int i=0; i<N; i++) {
				if (isSelected[i]) continue;
				if (map[cur][i] < dist[i]) dist[i] = map[cur][i];
			}
		}
		
		System.out.print(sum);
	}
	
	static int readInt() throws IOException {
		st.nextToken();
		return (int) st.nval;
	}
}
