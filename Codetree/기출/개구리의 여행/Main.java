/*
 * [코드트리] 기출
 * 문제: 개구리의 여행 (L13)
 * 링크: https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/frog-journey/description
 * 유형: Dijkstra
 * 수행 시간: 326ms / 메모리: 21MB
 * 제출: 2026-12-12 16:47
 */
import java.util.*;
import java.io.*;

// 시작위치(r1, c1), 도착위치(r2, c2)를 정한 뒤, 시작->도착 이동
// Q번의 여행계획에 대해, 각 여행별 최소 시간 출력(도착 불가능: -1)
// 초기 점프력: 1
//
public class Main {
    // [세 종류의 돌] 안전: . , 미끄러운: S, 천적: #
    static final char SAFE = '.', SLEEP = 'S', ENEMY = '#';
    static final int MAX_POWER = 5;    // 최대 점프력

    // 상하좌우
    static final int[] dr = {-1, 1, 0, 0};
    static final int[] dc = {0, 0, -1, 1};

    static int N;
    static char map[][];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        map = new char[N][N];

        for (int i=0; i<N; i++) {
            map[i] = br.readLine().toCharArray();
        }

        int Q = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for (int q=0; q<Q; q++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int sr = Integer.parseInt(st.nextToken())-1;
            int sc = Integer.parseInt(st.nextToken())-1;
            int tr = Integer.parseInt(st.nextToken())-1;
            int tc = Integer.parseInt(st.nextToken())-1;

            Frog f = new Frog(sr, sc, tr, tc, 1, 0);

            sb.append(dijkstra(f)).append("\n");
        }

        System.out.print(sb.toString().trim());
    }

    static int dijkstra(Frog f) {
        int[][][] dist = new int[N][N][MAX_POWER+1];
        for (int i=0; i<N; i++) {
            for (int j=0; j<N; j++) {
                Arrays.fill(dist[i][j], Integer.MAX_VALUE);
            }
        }

        PriorityQueue<Frog> pq = new PriorityQueue<>();
        pq.offer(f);
        dist[f.r][f.c][1] = 0;

        while (!pq.isEmpty()) {
            Frog cur = pq.poll();

            if (cur.totalTime > dist[cur.r][cur.c][cur.power]) {
                continue;
            }

            if (cur.r == f.tr && cur.c == f.tc) {
                return cur.totalTime;
            }

            // 1. 점프
            for (int i=0; i<4; i++) {
                int nr = cur.r + dr[i]*cur.power;
                int nc = cur.c + dc[i]*cur.power;

                if (nr<0 || nr>=N || nc<0 || nc>=N || map[nr][nc]!=SAFE) continue;

                int nt = cur.totalTime + 1;
                if (dist[nr][nc][cur.power] > nt && canPass(cur, i)) {
                    dist[nr][nc][cur.power] = nt;
                    pq.offer(new Frog(nr, nc, cur.tr, cur.tc, cur.power, nt));
                }
            }

            // 2. 점프력 증가
            int nt = cur.totalTime;
            for (int np=cur.power+1; np<=MAX_POWER; np++) {
                nt += np * np;
                if (dist[cur.r][cur.c][np] > nt) {
                    dist[cur.r][cur.c][np] = nt;
                    pq.offer(new Frog(cur.r, cur.c, cur.tr, cur.tc, np, nt));
                }
            }

            // 3. 점프력 감소
            for (int np=1; np<cur.power; np++) {
                nt = cur.totalTime + 1;

                if (dist[cur.r][cur.c][np] > nt) {
                    dist[cur.r][cur.c][np] = nt;
                    pq.offer(new Frog(cur.r, cur.c, cur.tr, cur.tc, np, nt));
                }
            }
        }

        return -1;
    }

    static boolean canPass(Frog f, int dir) {
        for (int p=1; p<f.power; p++) {
            if (map[f.r + dr[dir]*p][f.c + dc[dir]*p] == ENEMY) {
                return false;
            }
        }

        return true;
    }

    static class Frog implements Comparable<Frog>{
        int r, c;        // 현재 위치
        int tr, tc;        // 목표 위치
        int power;        // 점프력
        int totalTime;    // 총 소요 시간

        Frog(int r, int c, int tr, int tc, int power, int totalTime) {
            this.r = r;
            this.c = c;
            this.tr = tr;
            this.tc = tc;
            this.power = power;
            this.totalTime = totalTime;
        }

        @Override
        public int compareTo(Frog o) {
            return Integer.compare(this.totalTime, o.totalTime);
        }
    }
}
