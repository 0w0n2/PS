import java.util.*;
import java.io.*;

public class Main {
	
	// 최대 시간(최악)= N*ti = 2*10^9 * 30 -> long
	private static int N, M, rideTimes[];
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		// 0분에 모든 기구가 동시에 모든 인원을 태우는 경
		if (N<=M) {
			System.out.print(N);
			return;
		}
		
		rideTimes = new int[M]; // 놀이기구 별 운행시
		st = new StringTokenizer(br.readLine());
		
		long maxTime = 0; // 가장 오래 걸리는 놀이기구 운행 시
		
		for (int i=0; i<M; i++) {
			rideTimes[i] = Integer.parseInt(st.nextToken());
			maxTime = Math.max(maxTime, rideTimes[i]);
		}
		
		long lastTime = binarySearch(0, maxTime * N); // N명 모두 탑승하게 되는 시간 
		long remainRiders = N - getRidersUntil(lastTime-1); // t=lastTime 일 때 신규로 타게 되는 인원 수 
		
		for (int i=0; i<M; i++) { // t=lastTime일 때 신규로 탑승하는 놀이기구 조회 
			if (lastTime % rideTimes[i] != 0) continue;

			if (--remainRiders == 0) {
				System.out.print(i+1);
				return;
			}
		}
	}
	
	private static long binarySearch(long start, long end) {	
		long ans = end;
		
		while (start <= end) {
			long mid = (start + end) / 2; // 이 시간으로 모든 인원을 다 태워야 함.
			
			if (getRidersUntil(mid) >= N) {
				ans = mid;
				end = mid-1;
			} else {
				start = mid+1;
			}
		}
		
		return ans;
	}
	
	private static long getRidersUntil(long totalTime) {
		long peopleSum = 0;
		
		for (int rt : rideTimes) {
			peopleSum += totalTime / rt;
		}
		
		return peopleSum + M;
	}
}
