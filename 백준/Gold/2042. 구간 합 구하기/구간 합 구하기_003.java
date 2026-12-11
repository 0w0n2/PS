import java.util.*;
import java.io.*;

public interface Main {
	// update & 구간의 합 구하기
	// 구간의 합 최대: 2^63-1 * 10^6
	class SegTree {
		int size;
		int start;	// 리프노드 시작 idx
		long[] v;
		
		SegTree(int n) {
			size = n;
			start = 1;
			while (start < size) {
				start <<= 1; // *2;
			}
			
			v = new long[start << 1];	// n <= start <= 2n 
		}
		
		// 리프노드의 값으로 부모 구축
		void construct() {
			for (int i=start-1; i>=1; i--) {
				v[i] = v[i*2] + v[i*2+1];
			}
		}
		
		// i 리프노드 값과 속한 구간 업데이트
		void update(int i, long val) {
			i += start;
			long diff = val - v[i];
			
			while (i>0) {
				v[i] += diff;
				i >>= 1;
			}
		}
		
		long sum(int a, int b) {
			return sum(a, b, 1, 0, start-1);	// 닫힌 구간이면 끝도 포함되는 마지막 칸
		}
		
		// 닫힌 구간 합
		long sum(int a, int b, int node, int start, int end) {
			// 범위 밖
			if (b < start || end < a) return 0; 
			
			// 범위 안에 완전히 속하는 경우
			if (a <= start && end <= b) {
				return v[node];
			}
			
			// 걸친 구간 
			int mid = (start + end) / 2;
			return sum(a, b, node*2, start, mid) + sum(a, b, node*2+1, mid+1, end);
		}
	}
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		SegTree s = new SegTree(N);
		for (int i=0; i<N; i++) {
			s.v[s.start + i] = Long.parseLong(br.readLine());
		}
		s.construct();
		
		StringBuilder sb = new StringBuilder();
		for (int i=0; i<M+K; i++) {
			st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			long c = Long.parseLong(st.nextToken());
			
			if (a==1) {
				s.update(b-1, c);
			} else {
				sb.append(s.sum(b-1, (int) c-1)).append("\n");
			}
		}
		
		System.out.print(sb.toString().trim());
	}
}
