package graphs;

import java.io.*;
import java.util.*;

class Graph {
    int V;
    List<List<Integer>> adj;

    public Graph(int V)
    {
        this.V=V;
        adj=new ArrayList<>(V);

        for(int i=0;i<V;i++)
        {
            adj.add(new ArrayList<>());
        }
    }
    void addEdge(int u, int v)
    {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
    void bfs()
    {
        boolean visited[]=new boolean[V];
        Queue<Integer> q=new LinkedList<>();
        q.add(0);
        visited[0]=true;
        while(!q.isEmpty())
        {
            int u=q.poll();
            System.out.print(u+" ");
            for(int x: adj.get(u))
            {
                if(!visited[x])
                {
                    visited[x]=true;
                    q.add(x);
                }
            }
        }
    }
    void dfsHelper(int u, boolean[] visited)
    {
        System.out.print(u+" ");
        visited[u]=true;
        for (int x: adj.get(u))
        {
            if(!visited[x])
            {
                dfsHelper(x, visited);
            }
        }
    }
    void dfs()
    {
        int src=0;
        boolean[] visited=new boolean[V];
        dfsHelper(src,visited);
    }
    boolean CycledfsHelper(int u, boolean visited[], int par)
    {
        visited[u]=true;
        for(int x: adj.get(u))
        {
            if(!visited[x])
            {
                if(CycledfsHelper(x,visited,u))return true;
            }
            else if(x!=par)return true;
        }
        return false;
    }
    boolean Cycledfs()
    {
        boolean visited[]=new boolean[V];
        for(int i=0;i<V;++i)
        {
            if(!visited[i])
            {
                if(CycledfsHelper(i,visited,-1))return true;
            }
        }
        return false;
    }
    boolean CyclebfsHelper(int src, boolean visited[])
    {
        Queue<int[]> q=new LinkedList<>();
        q.offer(new int[]{src,-1});
        visited[src]=true;
        while(!q.isEmpty())
        {
            int[] curr=q.poll();
            int u=curr[0];
            int par=curr[1];
            for(int x: adj.get(u))
            {
                if(!visited[x])
                {
                    visited[x]=true;
                    q.offer(new int[]{x,u});
                }
                else if(x!=par)return true;
            }
        }
        return false;
    }
    boolean Cyclebfs()
    {
        boolean visited[]=new boolean[V];
        for(int i=0;i<V;++i)
        {
            if(CyclebfsHelper(i,visited))return true;
        }
        return false;
    }
}
