import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	
	private static class SegTree {
		int size;
		int start;
		long[] arr;
		
		// 생성
		SegTree(int n) {	// 노드 개
			size = n;
			start = 1;
			
			while (start < size) {
				start *= 2;
			}
			
			arr = new long[start * 2];
			// 최종 start 값: 리프노드의 값 
		}
		
		void construct() {	// 부모부터 자식 구축 
			for (int i=start-1; i>0; i--) {
				arr[i] = arr[i*2] + arr[i*2+1];
				// 부모는 자식 바이너리트리의 총합을 알고 있음 
			}
		}
		
		void update(int i, long val) {
			i += start;
			val -= arr[i];	// 변화량 
			
			while (i>0) {
				arr[i] += val;
				i /= 2;
			}
		}
		
		long sum(int left, int right) { 
			return sum(left, right, 1, 0, start);
		}
		
		private long sum(int left, int right, int node, int start, int end) {
			if (right <= start || end <= left) {
				return 0;	// 범위 밖에 있는 경우 
			}
			
			if (left <= start && end <= right) {
				return arr[node];	// 범위 안에 완전히 있는 경우 
			}
			
			// 그렇지 않다면 노드의 구간을 여러 부분으로 나누어 합을 구하기 
			// 구간을 2등분하면 왼쪽 것은 이 노드의 왼쪽 자식, 오른쪽 것은 오른쪽 자식이 표현하고 있음
			int mid = (start+end)/2;
			// 반열린 구간 
			return sum(left, right, node*2, start, mid) 
					+ sum(left, right, node*2 + 1, mid, end);
		}
		
	}
	
	private static class Node {
		
	}
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer stk = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(stk.nextToken());	// 수의 개수 
		int M = Integer.parseInt(stk.nextToken());	// 수의 변경이 일어나는 횟수 
		int K = Integer.parseInt(stk.nextToken());	// 구간의 합을 구하는 횟수 
		
		SegTree st = new SegTree(N);
		for (int i=0; i<N; i++) {
			st.arr[st.start + i] = Long.parseLong(br.readLine());
		}
		st.construct();
		
		StringBuilder sb = new StringBuilder();
		for (int i=0; i<M+K; i++) {
			stk = new StringTokenizer(br.readLine());
			switch (Integer.parseInt(stk.nextToken())) {
				case 1: 
					int idx = Integer.parseInt(stk.nextToken()) - 1;
					long val = Long.parseLong(stk.nextToken());
					st.update(idx, val);
					break;
				case 2:
					int left = Integer.parseInt(stk.nextToken()) - 1;
					int right = Integer.parseInt(stk.nextToken());	// inclusive 
					sb.append(st.sum(left, right)).append("\n");
					break;
			}
		}
		
		System.out.print(String.valueOf(sb).trim());
	}
}
