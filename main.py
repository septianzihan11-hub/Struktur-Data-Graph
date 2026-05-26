from collections import deque

class Graph:
    def __init__(self):
       #adjency list untuk alokasi memory dimanis
       self.adj_list={}

    #tambah vertex
    def add_vertex(self, vertex):
        if vertex not in self.adj_list:
            self.adj_list[vertex] = []
            print(f"Vertex '{vertex}' berhasil ditambahkan.")
        else:
            print(f"Vertex '{vertex}' sudah ada di dalam graph!")

    #hapus vertex
    def remove_vertex(self, vertex):
        if vertex in self.adj_list:
            for neighbor in self.adj_list[vertex]:
                self.adj_list[neighbor].remove(vertex)
            del self.adj_list[vertex]
            print (f"Vertex '{vertex}' beserta semua koneksinya berhasil dihapus.")
        else:
            print(f"Error: Vertex '{vertex}' tidak ditemukan!")

    #tambah edge
    def add_edge(self, v1, v2):
        #memastikan vertex sudah terdaftar
        if v1 in self.adj_list and v2 in self.adj_list:
            if v2 not in self.adj_list[v1]:
                self.adj_list[v1].append(v2)
                self.adj_list[v2].append(v1)
                print(f"Edge berhasil dibuat: {v1} <---> {v2}")
            else:
                print(f"Koneksi antara {v1} dan {v2} sudah ada!")
        else:
            print(f"Gagal! Pastikan kedua vertex sudah dibuat sebelumnya.")

    #hapus edge
    def remove_edge(self, v1, v2):
        if v1 in self.adj_list and v2 in self.adj_list:
            if v2 in self.adj_list[v1]:
                self.adj_list[v1].remove(v2)
                self.adj_list[v2].remove(v1)
                print(f"Edge antara {v1} dan {v2} berhasil diputus.")
            else:
                print(f"Tidak ada koneksi (Edge) antara {v1} dan {v2}.")
        else:
            print("Salah satu atau kedua Vertex tidak ditemukan!")

    #tampilkan graph
    def display(self):
        print("\n=== VISUALISASI ADJACENCY LIST ===")
        if not self.adj_list:
            print("Graph masih kosong.")
            return
        for vertex, edges in self.adj_list.items():
            koneksi = " -> ".join(edges) if edges else "Tidak terhubung kemana-pun"
            print(f"[{vertex}] terhubung dengan: {koneksi}")

    #traversal DFS
    def dfs(self, start_vertex):
        if start_vertex not in self.adj_list:
            print(f"Vertex '{start_vertex}' tidak ditemukan!")
            return
        
        visited = set()
        stack = [start_vertex]
        jalur = []

        while stack:
            current = stack.pop()
            if current not in visited:
                visited.add(current)
                jalur.append(current)
                # Tambahkan ke stack secara terbalik agar penjelajahan sesuai urutan input
                for neighbor in reversed(self.adj_list[current]):
                    if neighbor not in visited:
                        stack.append(neighbor)
        
        print("Jalur DFS:", " -> ".join(jalur))

    #traversal BFS
    def bfs(self, start_vertex):
        if start_vertex not in self.adj_list:
            print(f"Vertex '{start_vertex}' tidak ditemukan!")
            return

        visited = set([start_vertex])
        queue = deque([start_vertex])
        jalur = []

        while queue:
            current = queue.popleft()
            jalur.append(current)

            for neighbor in self.adj_list[current]:
                if neighbor not in visited:
                    visited.add(neighbor)
                    queue.append(neighbor)

        print("Jalur BFS:", " -> ".join(jalur))

#menu
def main():
    graph = Graph()
    
    while True:
        print("\n================================")
        print("      MENU GRAPH      ")
        print("================================")
        print("1. Tambah Vertex")
        print("2. Hapus Vertex")
        print("3. Tambah Edge")
        print("4. Hapus Edge")
        print("5. Tampilkan Graph")
        print("6. Traversal DFS")
        print("7. Traversal BFS")
        print("8. Quit")
        
        try:
            pilihan = int(input("Pilih Menu : "))
        except ValueError:
            print("Harap masukkan angka!")
            continue

        if pilihan == 1:
            v = input("Nama Vertex baru: ").strip()
            graph.add_vertex(v)
        elif pilihan == 2:
            v = input("Nama Vertex yang akan dihapus: ").strip()
            graph.remove_vertex(v)
        elif pilihan == 3:
            v1 = input("Vertex 1: ").strip()
            v2 = input("Vertex 2: ").strip()
            graph.add_edge(v1, v2)
        elif pilihan == 4:
            v1 = input("Vertex 1: ").strip()
            v2 = input("Vertex 2: ").strip()
            graph.remove_edge(v1, v2)
        elif pilihan == 5:
            graph.display()
        elif pilihan == 6:
            start = input("Mulai DFS dari Vertex: ").strip()
            graph.dfs(start)
        elif pilihan == 7:
            start = input("Mulai BFS dari Vertex: ").strip()
            graph.bfs(start)
        elif pilihan == 8:
            print("Sistem dihentikan. Memori dibebaskan.")
            break
        else:
            print("Menu tidak tersedia.")

if __name__ == "__main__":
    main()
