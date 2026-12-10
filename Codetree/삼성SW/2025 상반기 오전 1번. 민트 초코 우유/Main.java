/*
 * [코드트리] 삼성 SW 역량테스트 2025 상반기 오전 1번
 * 문제: 민트 초코 우유 (L12)
 * 링크: https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/mint-choco-milk/description
 * 유형: Simulation, BFS
 * 수행 시간: <시간>ms / 메모리: <메모리>MB
 * 제출: <YYYY-MM-DD HH:MM>
 */
import java.util.*;
import java.io.*;

public class Main {
    private static int N, T, food[][], b[][];
    
    private static final int[] dr = {-1, 1, 0, 0}; // 상, 하, 좌, 우
    private static final int[] dc = {0, 0, -1, 1};
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        N = Integer.parseInt(st.nextToken());    // 배열 크기 
        T = Integer.parseInt(st.nextToken());    // 일자 수 
        
        food = new int[N][N];    // 학생 별 선호 음식
        for (int i=0; i<N; i++) {
            String line = br.readLine();
            for (int j=0; j<N; j++) {
                // 민초우 TCM, 100: T, 010: C, 001: M
                if (line.charAt(j)=='T') {
                    food[i][j] = 1 << 2;
                } else if (line.charAt(j)=='C') {
                    food[i][j] = 1 << 1;
                } else {
                    food[i][j] = 1 << 0;
                }
            }
        }
        
        b = new int[N][N];    // 신앙심
        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0; j<N; j++) {
                b[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        StringBuilder sb = new StringBuilder();
        int[] order = {7, 6, 5, 3, 1, 2, 4}; // 민초우, 민초, 민우, 초우, 우유, 초코, 민
        
        for (int day=0; day<T; day++) {
            solution();
            
            int[] sum = new int[8];
            for (int i=0; i<N; i++) {
                for (int j=0; j<N; j++) {
                    sum[food[i][j]] += b[i][j];
                }
            }
            
            for (int i=0; i<7; i++) {
                sb.append(sum[order[i]]);
                if (i<6) sb.append(" ");
            }
            
            sb.append("\n");
        }
        
        System.out.print(sb.toString().trim());
    }
    
    private static void solution() {
        // 아침: 신앙심 +1 증가
        for (int i=0; i<N; i++) {
            for (int j=0; j<N; j++) {
                b[i][j]++;
            }
        }
        
        // 점심: 그룹 & 대표자 뽑기, 그룹별 신앙심 몰아주기
        boolean[][] isVisited = new boolean[N][N];
        ArrayList<Person> leaders = new ArrayList<>();
        
        for (int i=0; i<N; i++) {
            for (int j=0; j<N; j++) {
                if (isVisited[i][j]) continue;
                leaders.add(setGroup(isVisited, i, j));
            }
        }
        
        Collections.sort(leaders);
        boolean[][] isDepended = new boolean[N][N];
        
        // 저녁: 신앙심 전파
        for (Person leader : leaders) {
            if (isDepended[leader.r][leader.c]) continue;    // 방어상태 대표자는 전파 X
            
            int x = b[leader.r][leader.c] - 1;        // 간절함
            int dir = b[leader.r][leader.c] % 4;    // 전파 방향 
            b[leader.r][leader.c] = 1;
            
            int r = leader.r, c = leader.c;
            
            while (x>0) {
                int nr = r + dr[dir];
                int nc = c + dc[dir];
                
                if (nr<0 || nr>=N || nc<0 || nc>=N) break;
                
                // 전파
                if (food[leader.r][leader.c] != food[nr][nc]) {
                    int y = b[nr][nc];    // 전파 대상의 신앙심
                    
                    if (x > y) { // 강한 전파 
                        food[nr][nc] = food[leader.r][leader.c];
                        x -= (y+1);
                        b[nr][nc]++;
                        isDepended[nr][nc] = true;
                    } else {    // 약한 전파
                        food[nr][nc] |= food[leader.r][leader.c];    // 합집합 
                        b[nr][nc] += x;
                        x = 0;
                        isDepended[nr][nc] = true;
                    }
                }
                
                r = nr;
                c = nc;
            }
        }
    }
    
    private static Person setGroup(boolean[][] isVisited, int sr, int sc) {
        Queue<int[]> q = new ArrayDeque<>();
        isVisited[sr][sc] = true;
        q.offer(new int[] {sr, sc});
        b[sr][sc]--;
        
        int shareB = 1;
        Person leader = new Person(sr, sc);
        
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            
            for (int i=0; i<4; i++) {
                int nr = cur[0] + dr[i];
                int nc = cur[1] + dc[i];
                
                if (nr<0 || nr>=N || nc<0 || nc>=N || isVisited[nr][nc]) continue;
                if (food[nr][nc] != food[sr][sc]) continue;
                
                isVisited[nr][nc] = true;
                q.offer(new int[] {nr, nc});
                b[nr][nc]--;
                Person p = new Person(nr, nc);
                if (p.compareTo(leader) < 0) {
                    leader = p;
                }
                shareB++;
            }
        }
        
        b[leader.r][leader.c] += shareB;
        
        return leader;
    }
    
    private static class Person implements Comparable<Person>{
        int r, c;
        
        Person(int r, int c) {
            this.r=r;
            this.c=c;
        }
        
        @Override    // 0순위: 선호음식 단일->이중->삼중, 1순위: 신앙심 높은, 2순위: r작은, 3순위: c작은 
        public int compareTo(Person o) {
            int ca = Integer.bitCount(food[this.r][this.c]);
            int cb = Integer.bitCount(food[o.r][o.c]);
            
            if (ca != cb) { // 리더 정렬용
                return Integer.compare(ca, cb);
            } else if (b[this.r][this.c]!=b[o.r][o.c]) {
                return Integer.compare(b[o.r][o.c], b[this.r][this.c]);
            } else if (this.r!=o.r) {
                return Integer.compare(this.r, o.r);
            }
            return Integer.compare(this.c, o.c);
        }
    }
}
