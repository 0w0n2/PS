import java.util.*;
import java.io.*;

public class Main {
    private static final StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
    private static final ArrayList<ArrayList<Node>> map = new ArrayList<>();
    private static boolean[] isVisible;

    // N<=10^5
    // t<=10^5
    // N*t <= 10^10 -> long

    public static void main(String[] args) throws IOException {
        int N = readInt();
        int M = readInt();

        isVisible = new boolean[N]; // true: 시야에 보이는 노드
        for (int i=0; i<N; i++) {
            isVisible[i] = (readInt() == 1);
            map.add(new ArrayList<>());
        }

        for (int i=0; i<M; i++) {
            int a = readInt();
            int b = readInt();
            int t = readInt();

            map.get(a).add(new Node(b, t));
            map.get(b).add(new Node(a, t));
        }

        System.out.print(solution(N));
    }

    private static long solution(int N) {
        PriorityQueue<Node> pq = new PriorityQueue<>((o1, o2) -> Long.compare(o1.time, o2.time));
        long[] dist = new long[N]; // N*t 최대 10^10

        Arrays.fill(dist, Long.MAX_VALUE);
        dist[0] = 0;

        pq.offer(new Node(0, 0));

        while (!pq.isEmpty()) {
            Node cur = pq.poll();

            if (cur.v == N-1) {
                return cur.time;
            }

            if (cur.time > dist[cur.v]) {
                continue;
            }

            for (Node next : map.get(cur.v)) {
                if (next.v != N-1 && isVisible[next.v]) {
                    continue;
                }

                long nextTime = next.time + cur.time;
                if (nextTime < dist[next.v]) {
                    dist[next.v] = nextTime;
                    pq.offer(new Node(next.v, nextTime));
                }
            }
        }

        return -1;
    }

    private static int readInt() throws IOException {
        st.nextToken();
        return (int) st.nval;
    }

    private static class Node {
        int v;
        long time;
        Node(int v, long time) {
            this.v = v;
            this.time = time;
        }
    }
}