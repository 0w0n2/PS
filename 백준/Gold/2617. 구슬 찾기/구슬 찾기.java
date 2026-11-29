import java.util.*;
import java.io.*;

public class Main {
    private static final StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    public static void main(String[] args) throws IOException {
        int N = readInt(); // 구슬 개수
        int M = readInt(); // 간선 개수

        boolean[][] map = new boolean[N][N];
        for (int i=0; i<M; i++) {
            map[readInt()-1][readInt()-1] = true; // a>b
        }

        // floyd로 모든 간선을 연결
        for (int k=0; k<N; k++) {
            for (int i=0; i<N; i++) {
                for (int j=0; j<N; j++) {
                    if (map[i][k] && map[k][j]) {
                        map[i][j] = true;
                    }
                }
            }
        }

        // 확실히 무겁고/작은 상대 구슬 카운팅
        int[][] cnt = new int[N][2];
        for (int i=0; i<N; i++) {
            for (int j=0; j<N; j++) {
                if (map[i][j]) {
                    cnt[i][0]++;
                    cnt[j][1]++;
                }
            }
        }

        int res = 0;
        for (int[] c : cnt) {
            if (c[0] > (N-1)/2 || c[1] > (N-1)/2) res++;
        }

        System.out.print(res);
    }

    private static int readInt() throws IOException {
        st.nextToken();
        return (int) st.nval;
    }
}
