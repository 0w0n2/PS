import java.util.*;
import java.io.*;

// 사람		1<= M <= 10^9
// 입국심사대	1<= N <= 10^5
// Tk: k번 심사관의 심사 소요시간 	1<= Tk <= 10^9
// 소요시간 최대: M*Tk = 10^18 	long
// 심사를 '마치는 데' 걸리는 시간 산출
public class Main {
	
	private static int GATE_CT, PEOPLE_CT, times[];
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		GATE_CT = Integer.parseInt(st.nextToken());	// 입국심사대 수 
		PEOPLE_CT = Integer.parseInt(st.nextToken());	// 사람 수  
		
		times = new int[GATE_CT];	// 심사대별 소요시간 
		
		for (int i=0; i<GATE_CT; i++) {
			times[i] = Integer.parseInt(br.readLine());
		}
		
		Arrays.sort(times);	// 오름차순 정렬 
		
		System.out.print(binarySearch(0, (long) times[0] * PEOPLE_CT));
	}
	
	private static long binarySearch(long start, long end) {
		long ans = end;
		
		while (start <= end) {
			long mid = (start + end) / 2;
			
			long passCt = 0; 
			
			for (int i=0; i<GATE_CT && passCt<PEOPLE_CT; i++) {
				passCt += mid / times[i]; // 마치는 시간 기준이므로 버림 나누기
			}
			
			if (passCt >= PEOPLE_CT) {
				ans = mid;
				end = mid-1;
			} else {
				start = mid+1;
			}
		}
		
		return ans;
	}
}
