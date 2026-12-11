/*
 * [코드트리] 삼성 SW 역량테스트 2026 하반기 오후 1번
 * 문제: 호수의 물결 (L13)
 * 링크: https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/wave-of-lake/description
 * 유형: Simulation, BFS
 * 수행 시간: 337ms / 메모리: 22MB
 * 제출: 2026-12-12 00:03
 */
import java.util.*;
import java.io.*;

public class Main {
    static int N, M;
    static final int MAX_TURN = 50;
    static final int[] dr = {0, 0, -1, 1};
    static final int[] dc = {-1, 1, 0, 0};
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        
        StringBuilder sb = new StringBuilder();
        for (int i=1; i<=T; i++) {
            sb.append(String.format("#%d ", i));

            StringTokenizer st = new StringTokenizer(br.readLine());
            
            N = Integer.parseInt(st.nextToken());    // 호수의 행 수 5~30
            M = Integer.parseInt(st.nextToken());    // 호수의 열 수 5~30
            int K = Integer.parseInt(st.nextToken());    // 투석기 수 1~50
            
            // 투석기: r=N-1에 놓임.
            
            ArrayList<int[]>[] fallAt = new ArrayList[MAX_TURN+1];    // fallAt[t] = t턴에 떨어지는 돌
            for (int t=1; t<=50; t++) {
                fallAt[t] = new ArrayList<>();
            }
            
            int maxTurn = 0;
            for (int k=0; k<K; k++) {
                st = new StringTokenizer(br.readLine());
                
                int c = Integer.parseInt(st.nextToken());    // 투석기가 놓인 열 
                int s = Integer.parseInt(st.nextToken());    // 발사 시작 시간
                int d = Integer.parseInt(st.nextToken());    // 발사 간격
                int a = Integer.parseInt(st.nextToken());    // 돌 무게 
                int h = Integer.parseInt(st.nextToken());    // 날아가는 거리 
                int p = Integer.parseInt(st.nextToken());    // 돌 개수
                
                for (int j=0; j<p; j++) {
                    int start = s + d*j;    // 시간 s부터 d초 간격으로 1개씩 날림
                    int fall = start + h - 1;
                    
                    maxTurn = Math.max(maxTurn, Math.min(fall, MAX_TURN));
                    
                    if (fall > MAX_TURN) continue;
                    
                    fallAt[fall].add(new int[] {N-h, c, a});    // 행, 열, 무게
                }
            }
            
            
            int[][] dust = new int[N][M];            // 혼탁도
            
            for (int t=1; t<=maxTurn; t++) {
                int[][] wave = new int[N][M];    // 물결 세기
                
                // 3단계: 돌 낙하
                for (int[] stone : fallAt[t]) {
                    for (int x=0; x<N; x++) {
                        for (int y=0; y<M; y++) {
                            int dist = Math.abs(x-stone[0]) + Math.abs(y-stone[1]);
                            int w = 3 * stone[2] - 5 * dist;
                            
                            if (w>0) {
                                wave[x][y] += w;
                            }
                        }
                    }
                }
                
                // 4단계: 점수 계산
                int sc = 0;
                for (int x=0; x<N; x++) {
                    for (int y=0; y<M; y++) {
                        sc += Math.max(0, wave[x][y] - dust[x][y]);
                    }
                }
                
                sb.append(sc).append(" ");
                
                // 5단계: 가라앉기
                int[][] offset = new int[N][M];
                
                for (int x=0; x<N; x++) {
                    for (int y=0; y<M; y++) {
                        if (dust[x][y]==0) continue;
                        
                        boolean flag = true;
                        
                        for (int k=0; k<4; k++) {
                            int nr = x + dr[k];
                            int nc = y + dc[k];
                            
                            // 격자 밖이거나 흙탕물이 없으면 -2
                            if (nr<0 || nr>=N || nc<0 || nc>=M || dust[nr][nc] == 0) {
                                flag = false;
                                break;
                            } 
                        }
                        
                        offset[x][y] = flag ? -1 : -2;
                    }
                }
                
                for (int x=0; x<N; x++) {
                    for (int y=0; y<M; y++) {
                        dust[x][y] = Math.max(0, dust[x][y] + offset[x][y]);
                    }
                }
                
                // 6단계: 물살
                for (int y=1; y<M; y++) {
                    for (int x=0; x<N; x++) {
                        dust[x][y-1] = dust[x][y];
                        
                        if (y==M-1) {
                            dust[x][y] = 0;
                        }
                    }
                }
                
                // 7단계: 흙탕물 일기
                // wave > 0 인 칸을 BFS로 묶어서, 덩어리마다 (합 / 칸 수)를 dust에 합산
                boolean[][] isVisited = new boolean[N][M];
                for (int x=0; x<N; x++) {
                    for (int y=0; y<M; y++) {
                        if (wave[x][y] > 0 && !isVisited[x][y]) {
                            bfs(x, y, isVisited, wave, dust);
                        }
                    }
                }
            }
        
            sb.append("\n");
        }
        
        System.out.print(sb.toString().trim());
    }
    
    static void bfs(int sr, int sc, boolean[][] isVisited, int[][] wave, int[][] dust) {
        Queue<int[]> q = new ArrayDeque<>();
        ArrayList<int[]> group = new ArrayList<>();
        
        isVisited[sr][sc] = true;
        q.offer(new int[] {sr, sc});
        group.add(new int[] {sr, sc});
        
        int waveSum = wave[sr][sc];
        int ct = 1;
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            
            for (int i=0; i<4; i++) {
                int nr = cur[0] + dr[i];
                int nc = cur[1] + dc[i];
                
                if (nr<0 || nr>=N || nc<0 || nc>=M || isVisited[nr][nc] || wave[nr][nc]==0) continue;
                
                waveSum += wave[nr][nc];
                ct++;
                isVisited[nr][nc] = true;
                q.offer(new int[] {nr, nc});
                group.add(new int[] {nr, nc});
            }
        }
        
        int mean = waveSum / ct;
        for (int[] g : group) {
            dust[g[0]][g[1]] += mean;
        }
    }
}
