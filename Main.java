import java.util.*;

class Graph {
    // hashmap bertindak sebagai adjacency list
    private Map<String, List<String>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }

    // tambah vartex
    public void addVertex(String vertex) {
        // cek duplikasi key di hashmap
        if (!adjList.containsKey(vertex)) {
            adjList.put(vertex, new ArrayList<>());
            System.out.println("Vertex '" + vertex + "' berhasil ditambahkan.");
        } else {
            System.out.println("Vertex '" + vertex + "' sudah ada di dalam Graph!");
        }
    }

    // hapus vertex
    public void removeVertex(String vertex) {
        if (adjList.containsKey(vertex)) {
            // putus semua edge dari vertex ini yang terhubung ke vertex lain
            List<String> neighbors = adjList.get(vertex);
            for (String neighbor : neighbors) {
                adjList.get(neighbor).remove(vertex);
            }
            // hapus vertex
            adjList.remove(vertex);
            System.out.println("Vertex '" + vertex + "' beserta semua koneksinya berhasil dihapus.");
        } else {
            System.out.println("Error: Vertex '" + vertex + "' tidak ditemukan!");
        }
    }

    // tambah edge
    public void addEdge(String v1, String v2) {
        // validasi kedua vertex
        if (adjList.containsKey(v1) && adjList.containsKey(v2)) {
            if (!adjList.get(v1).contains(v2)) {
                adjList.get(v1).add(v2);
                adjList.get(v2).add(v1);
                System.out.println("Edge berhasil dibuat: " + v1 + " <---> " + v2);
            } else {
                System.out.println("Koneksi antara " + v1 + " dan " + v2 + " sudah ada!");
            }
        } else {
            System.out.println("Gagal! Pastikan kedua Vertex sudah dibuat sebelumnya.");
        }
    }

    // hapus edge
    public void removeEdge(String v1, String v2) {
        if (adjList.containsKey(v1) && adjList.containsKey(v2)) {
            if (adjList.get(v1).contains(v2)) {
                // hapus referensi secara dua arah
                adjList.get(v1).remove(v2);
                adjList.get(v2).remove(v1);
                System.out.println("Edge antara " + v1 + " dan " + v2 + " berhasil diputus.");
            } else {
                System.out.println("Tidak ada koneksi (Edge) antara " + v1 + " dan " + v2 + ".");
            }
        } else {
            System.out.println("Salah satu atau kedua Vertex tidak ditemukan!");
        }
    }

    // tampilkan graph
    public void display() {
        System.out.println("\n=== VISUALISASI ADJACENCY LIST ===");
        if (adjList.isEmpty()) {
            System.out.println("Graph masih kosong.");
            return;
        }
        for (Map.Entry<String, List<String>> entry : adjList.entrySet()) {
            String vertex = entry.getKey();
            List<String> edges = entry.getValue();
            String koneksi = edges.isEmpty() ? "Tidak terhubung kemana-pun" : String.join(" -> ", edges);
            System.out.println("[" + vertex + "] terhubung dengan: " + koneksi);
        }
    }

    // dfs
    public void dfs(String startVertex) {
        if (!adjList.containsKey(startVertex)) {
            System.out.println("Vertex '" + startVertex + "' tidak ditemukan!");
            return;
        }

        Set<String> visited = new HashSet<>();
        Stack<String> stack = new Stack<>();
        List<String> jalur = new ArrayList<>();

        stack.push(startVertex);

        while (!stack.isEmpty()) {
            String current = stack.pop();

            if (!visited.contains(current)) {
                visited.add(current);
                jalur.add(current);

                List<String> neighbors = adjList.get(current);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    String neighbor = neighbors.get(i);
                    if (!visited.contains(neighbor)) {
                        stack.push(neighbor);
                    }
                }
            }
        }
        System.out.println("Jalur DFS: " + String.join(" -> ", jalur));
    }

    // bfs
    public void bfs(String startVertex) {
        if (!adjList.containsKey(startVertex)) {
            System.out.println("Vertex '" + startVertex + "' tidak ditemukan!");
            return;
        }

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        List<String> jalur = new ArrayList<>();

        visited.add(startVertex);
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            jalur.add(current);

            for (String neighbor : adjList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println("Jalur BFS: " + String.join(" -> ", jalur));
    }
}

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();
        Scanner input = new Scanner(System.in);
        int pilihan = -1;

        do {
            System.out.println("\n========================");
            System.out.println("       MENU GRAPH       ");
            System.out.println("========================");
            System.out.println("1. Tambah Vertex");
            System.out.println("2. Hapus Vertex");
            System.out.println("3. Tambah Edge");
            System.out.println("4. Hapus Edge");
            System.out.println("5. Tampilkan Graph");
            System.out.println("6. Traversal DFS");
            System.out.println("7. Traversal BFS");
            System.out.println("8. Quit");
            System.out.print("Pilih Menu : ");

            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Harap masukkan angka yang valid!");
                continue;
            }

            switch (pilihan) {
                case 1:
                    System.out.print("Nama Vertex baru: ");
                    graph.addVertex(input.nextLine().trim());
                    break;
                case 2:
                    System.out.print("Nama Vertex yang akan dihapus: ");
                    graph.removeVertex(input.nextLine().trim());
                    break;
                case 3:
                    System.out.print("Vertex 1: ");
                    String v1 = input.nextLine().trim();
                    System.out.print("Vertex 2: ");
                    String v2 = input.nextLine().trim();
                    graph.addEdge(v1, v2);
                    break;
                case 4:
                    System.out.print("Vertex 1: ");
                    String rv1 = input.nextLine().trim();
                    System.out.print("Vertex 2: ");
                    String rv2 = input.nextLine().trim();
                    graph.removeEdge(rv1, rv2);
                    break;
                case 5:
                    graph.display();
                    break;
                case 6:
                    System.out.print("Mulai DFS dari Vertex: ");
                    graph.dfs(input.nextLine().trim());
                    break;
                case 7:
                    System.out.print("Mulai BFS dari Vertex: ");
                    graph.bfs(input.nextLine().trim());
                    break;
                case 8:
                    System.out.println("Sistem dihentikan. Memori dibebaskan.");
                    break;
                default:
                    System.out.println("Menu tidak tersedia.");
            }
        } while (pilihan != 8);

        input.close();
    }
}