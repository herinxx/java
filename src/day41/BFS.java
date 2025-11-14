package day41;

import java.util.*;

public class BFS {

    // BFS from given source s
    static ArrayList<Integer> bfsOfGraph(
        ArrayList<ArrayList<Integer>> adj, int s) {
        int V = adj.size();
        
        // create an array to store the traversal
        ArrayList<Integer> res = new ArrayList<Integer>();
        
        // Create a queue for BFS
        Queue<Integer> q = new LinkedList<>();
        
        // Initially mark all the vertices as not visited
        boolean[] visited = new boolean[V];
        
        // Mark source node as visited and enqueue it
        visited[s] = true;
        q.add(s); // add to Q 
        
        // Iterate over the queue
        while (!q.isEmpty()) {
            System.out.println("inside while");
            // Dequeue a vertex from queue and store it
            int curr = q.poll();	//vip
           res.add(curr);		//vip
            
            // Get all adjacent vertices of the dequeued 
            // vertex curr If an adjacent has not been 
            // visited, mark it visited and enqueue it
            for (int x : adj.get(curr)) {
                if (!visited[x]) {
                    visited[x] = true;  //vip
                    q.add(x);		//vip
                }
            }
        }
        return res;
    }
    
    public static void main(String[] args) {
        
        // create the adjacency list
        // { {2, 3, 1}, {0}, {0, 4}, {0}, {2} }
    	// new idea 
    	
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        adj.add(new ArrayList<>(Arrays.asList(2, 3, 1)));
        adj.add(new ArrayList<>(Arrays.asList(0)));       
        adj.add(new ArrayList<>(Arrays.asList(0, 4)));       
        adj.add(new ArrayList<>(Arrays.asList(0)));          
        adj.add(new ArrayList<>(Arrays.asList(2)));          
        
        int src = 0;
        ArrayList<Integer> ans = bfsOfGraph(adj, src);
        System.out.println("ans = "+ans);
        for (int i : ans) {
            System.out.print(i + " ");
        }
    }
}


