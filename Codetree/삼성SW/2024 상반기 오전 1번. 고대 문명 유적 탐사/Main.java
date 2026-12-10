/*
 * [코드트리] 삼성 SW 역량테스트 2024 상반기 오전 1번
 * 문제: 고대 문명 유적 탐사 (L12)
 * 링크: https://www.codetree.ai/ko/frequent-problems/samsung-sw/problems/ancient-ruin-exploration/description
 * 유형: Simulation, BFS
 * 수행 시간: 264ms / 메모리: 17MB
 * 제출: 2026-12-10 21:13
 */
import java.util.*;
import java.io.*;

public class Main {
    private static int maxValue = Integer.MIN_VALUE;
    private static int K, M;

    private static final int[] dr = {0, 0, 1, -1};
    private static final int[] dc = {1, -1, 0, 0};
    private static Queue<Integer> walls = new ArrayDeque<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        K = Integer.parseInt(st.nextToken());     // 탐사 반복 횟수
        M = Integer.parseInt(st.nextToken());    // 벽에 적힌 유물 조각 개수

        int[][] map = new int[5][5];

        for (int i=0; i<5; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0; j<5; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 벽에 적힌 유물 조각 입력 필요
        st = new StringTokenizer(br.readLine());
        for (int i=0; i<M; i++) {
            walls.offer(Integer.parseInt(st.nextToken()));
        }

        StringBuilder sb = new StringBuilder();
        for (int i=0; i<K; i++) {
            int total = selectCenter(map);
            if (total==0) {
                break;
            }
            sb.append(total).append(" ");
        }

        System.out.print(sb.toString().trim());
    }

    // 최적의 회전 중심 좌표와 각도를 선택하는
    private static int selectCenter(int[][] map) {
        int total = 0;
        int best = Integer.MIN_VALUE;
        ArrayList<int[]> bestRelics = new ArrayList<>();
        int[][] bestNm = new int[5][5];

        for (int d=1; d<=3; d++) {    // 1순위: 각도
            for (int j=1; j<4; j++) {    // 2순위: 열
                for (int i=1; i<4; i++) {    // 3순위: 행
                    int[][] nm = map;
                    for (int t=0; t<d; t++) {    // 각도만큼 누적
                        nm = rotateBy90(i, j, nm);
                    }

                    ArrayList<int[]> relics = getRelics(nm);

                    if (best < relics.size()) {
                        best = relics.size();
                        bestRelics = relics;
                        bestNm = nm;
                    }
                }
            }
        }

        // 연쇄 획득
        while (!bestRelics.isEmpty()) {
            total += bestRelics.size();

            bestRelics.sort((o1, o2) -> o1[1]!=o2[1] ? o1[1]-o2[1] : o2[0]-o1[0]); // 열 내림차순, 행 내림차순

            for (int[] r : bestRelics) {
                int wall = walls.poll();
                bestNm[r[0]][r[1]] = wall;
            }

            bestRelics = getRelics(bestNm);
        }


        for (int i=0; i<5; i++) {
            map[i] = bestNm[i].clone();
        }

        return total;
    }

    // 90도 회전
    private static int[][] rotateBy90(int cr, int cc, int[][] map) {
        int[][] rotatedMap = new int[5][5];

        for (int i=0; i<5; i++) rotatedMap[i] = map[i].clone();

        int sr = cr-1, sc = cc-1; // 회전하는 가장 좌측상단 인덱스

        for (int i=0; i<3; i++) {
            for (int j=0; j<3; j++) {
                // 90도 회전: 대각전치 + 좌우변환 new[i][j] = map[N-1-j][i]
                rotatedMap[sr+i][sc+j] = map[sr+2-j][sc+i];
            }
        }

        return rotatedMap;
    }

    private static ArrayList<int[]> getRelics(int[][] rotatedMap) {
        ArrayList<int[]> relics = new ArrayList<int[]>(); // 사라지는 유물 좌표 리스트

        int[][] nm = new int[5][5];
        for (int i=0; i<5; i++) nm[i] = rotatedMap[i].clone();

        for (int i=0; i<5; i++) {
            for (int j=0; j<5; j++) {
                if (nm[i][j] == -1) continue;

                ArrayList<int[]> candidate = bfs(i, j, nm);
                if (candidate.size() >= 3) {
                    relics.addAll(candidate);
                }
            }
        }

        return relics;
    }

    private static ArrayList<int[]> bfs(int sr, int sc, int[][] map) {
        ArrayList<int[]> res = new ArrayList<int[]>();

        Queue<int[]> q = new ArrayDeque<int[]>();
        q.offer(new int[] {sr, sc});
        res.add(new int[] {sr, sc});


        int target = map[sr][sc];
        map[sr][sc] = -1;

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            for (int i=0; i<4; i++) {
                int nr = cur[0] + dr[i];
                int nc = cur[1] + dc[i];

                if (nr<0 || nr>=5 || nc<0 || nc>=5 || map[nr][nc]==-1) continue;
                if (map[nr][nc] != target) continue;

                map[nr][nc] = -1;
                q.offer(new int[] {nr, nc});
                res.add(new int[] {nr, nc});
            }
        }

        return res;
    }
}
