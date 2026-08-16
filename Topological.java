package graphs;

import java.util.*;
public class Topological
{
    public static void main(String[]args)
    {
        DirectedGraph g=new DirectedGraph(6);
        g.addEdge(4,0);
        g.addEdge(5,0);
        g.addEdge(4,1);
        g.addEdge(5,2);
        g.addEdge(2,3);
        g.addEdge(3,1);
        g.TopologicalSort();
    }
}
