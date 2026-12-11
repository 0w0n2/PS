/*
 * [코드트리] 기출
 * 문제: 아기 바다거북의 대모험: 해저 화산 지대 (L12)
 * 링크: https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/a-little-sea-turtles-big-adventure/description
 * 유형: Simulation, BFS
 * 수행 시간: 103ms / 메모리: 9MB
 * 제출: 2026-12-12 01:40
 */
import java.util.*;
import java.io.*;

public class Main {
    // 시뮬레이션은 최대 100턴
    // 산호초: 1, 바다거북: 2, 죽은거북: 3
    static final int PLANT=1, TUR=2, DEAD_TUR=3, INF=-1;
    static Turtle[] turtles;
    static Mountain[] mountains;
    static int N, M, K, map[][];

    static final int[] dr = {0, 1, 0, -1}; // 우선순위: 우, 하, 좌, 상
    static final int[] dc = {1, 0, -1, 0};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());    // 바다거북 수
        K = Integer.parseInt(st.nextToken());    // 해저 화산 수

        map = new int[N][N];
        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0; j<N;j ++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        turtles = new Turtle[M];
        mountains = new Mountain[K];

        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            turtles[i] = new Turtle(i, r, c, INF, false);    // 도착 못하면 -1
            map[r][c] = TUR;
        }

        for (int i=0; i<K; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            int P = Integer.parseInt(st.nextToken());
            mountains[i] = new Mountain(r, c, P, 0, false);
        }

        int ct = 0;    // 도착하거나 화석이 된 거북 수
        for (int step=1; step<=100; step++) {
            if (ct == M) break;        // 모두 완료

            // 1단계: 바다거북 이동
            for (int i=0; i<M; i++) {
                Turtle t = turtles[i];
                if (t.isDone) continue;
                int[] res = moveTurtle(i);

                if (res[0] != -1) {    // 거북이 이동 결과는 다음 거북이 경로 탐색에 반영됨.
                    map[t.r][t.c] = 0;

                    if (res[0] == N-1 && res[1] == N-1) {
                        t.isDone = true;
                        t.t = step;
                        ct++;
                    } else {
                        t.r = res[0];
                        t.c = res[1];

                        map[t.r][t.c] = TUR;
                    }
                }
            }

            int[][] fire = new int[N][N];

            // 화산 압력 증가
            for (Mountain m : mountains) {
                m.curPressure += 10;
            }

            // 폭발(새로 터지는 화산이 없을 때까지 반복)
            boolean isChanged = true;
            while (isChanged) {
                isChanged = false;
                for (Mountain m : mountains) {
                    if (!m.isBomb && m.curPressure + fire[m.r][m.c] >= m.P) {
                        bombMountain(fire, m);
                        isChanged = true;
                    }
                }
            }

            // 화석화: 칸의 열기가 20 이상
            for (Turtle t : turtles) {
                if (t.isDone) continue;
                if (fire[t.r][t.c] >= 20) {
                    map[t.r][t.c] = DEAD_TUR;
                    t.isDone = true;
                    ct++;
                }
            }

            // 환경 초기화
            for (Mountain m : mountains) {
                if (m.isBomb) {
                    m.curPressure = 0;
                    m.isBomb = false;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (Turtle t : turtles) {
            sb.append(t.t).append("\n");
        }
        System.out.print(sb.toString().trim());

    }

    static void bombMountain(int[][] fire, Mountain m) {
        m.isBomb = true;
        fire[m.r][m.c] += m.P;

        for (int k=0; k<4; k++) {
            int r = m.r;
            int c = m.c;
            int f = m.P;    // 초기 열기

            // 열기 값이 0이 되거나 산호초를 만나면 중단
            while (true) {
                f/=2;
                if (f==0) break;

                int nr = r + dr[k], nc = c + dc[k];

                if (nr<0 || nr>=N || nc<0 || nc>=N || map[nr][nc]==PLANT) break;    // 산호초를 만나면 중단

                fire[nr][nc] += f;
                r = nr;
                c = nc;
            }
        }
    }

    static int[] moveTurtle(int ti) {
        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] isVisited = new boolean[N][N];

        Turtle t = turtles[ti];

        isVisited[t.r][t.c] = true;
        q.offer(new int[] {t.r, t.c, -1, -1});

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            if (cur[0] == N-1 && cur[1] == N-1) {
                return new int[]{cur[2], cur[3]};
            }

            for (int k=0; k<4; k++) {
                int nr = cur[0] + dr[k];
                int nc = cur[1] + dc[k];

                if (nr<0 || nr>=N || nc<0 || nc>=N || isVisited[nr][nc]) continue;
                if (map[nr][nc] != 0) continue;    // 다른 거북, 화석, 산호초는 지나갈 수 없음.

                isVisited[nr][nc] = true;
                if (cur[2] == -1) {
                    q.offer(new int[] {nr, nc, nr, nc});
                } else {
                    q.offer(new int[] {nr, nc, cur[2], cur[3]});
                }
            }
        }

        return new int[]{-1, -1};
    }

    static class Turtle {
        int id, r, c, t;
        boolean isDone;

        Turtle(int id, int r, int c, int t, boolean isDone) {
            this.id = id;
            this.r = r;
            this.c = c;
            this.t = t;
            this.isDone = isDone;
        }
    }

    static class Mountain {
        int id, r, c, P, curPressure;
        boolean isBomb;

        Mountain(int r, int c, int P, int curPressure, boolean isBomb) {
            this.r = r;
            this.c = c;
            this.P = P;
            this.curPressure = curPressure;
            this.isBomb = isBomb;
        }
    }
}
