package graphs;

import java.io.*;
import java.util.*;
class CycleinGraphs
{
    public static void main(String[]args)
    {
        Graph g=new Graph(4);
        g.addEdge(0,1);
        g.addEdge(0,2);
        g.addEdge(0,3);
        g.addEdge(1,2);
        g.bfs();
        System.out.println();
        g.dfs();
        System.out.println();
        System.out.println(g.Cycledfs());
        System.out.println();
        System.out.println(g.Cyclebfs());

    }
}