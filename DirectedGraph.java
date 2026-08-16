package graphs;
import java.util.*;

public class DirectedGraph
{
    int V;
    List<List<Integer>> adj;
    DirectedGraph(int V)
    {
        this.V = V;
        adj = new ArrayList<>();

        for(int i=0;i<V;i++)
        {
            adj.add(new ArrayList<>());
        }
    }
    void addEdge(int v,int w)
    {
        adj.get(v).add(w);
    }
    boolean IsCycleDFSHelper(int src, boolean visited[], boolean recPath[])
    {
        visited[src]=true;
        recPath[src]=true;
        for(int x:adj.get(src))
        {
            if(!visited[x])
            {
                if(IsCycleDFSHelper(x,visited,recPath)) return true;
            }
            if(recPath[x]) return true;
        }
        recPath[src]=false;
        return false;
    }
    boolean IsCycleDFS()
    {
        boolean visited[]=new boolean[V];
        boolean recPath[]=new boolean[V];
        for(int i=0;i<V;i++)
        {
            if(!visited[i])
            {
                if(IsCycleDFSHelper(i,visited,recPath)) return true;
            }
        }
        return false;
    }
    void TopologicalDFS(int curr, boolean[] visited, Stack<Integer> stack)
    {
        visited[curr]=true;
        for(int x:adj.get(curr))
        {
            if(!visited[x])TopologicalDFS(x,visited,stack);
        }
        stack.push(curr);
    }
    void TopologicalSort()
    {
        boolean visited[]=new boolean[V];
        Stack <Integer> st=new Stack<>();
        for(int i=0;i<V;++i)
        {
            if(!visited[i])TopologicalDFS(i,visited,st);
        }
        while(!st.empty())
        {
            System.out.println(st.pop()+" ");
        }
    }

}
