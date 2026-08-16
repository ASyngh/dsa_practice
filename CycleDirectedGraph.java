package graphs;

import java.io.*;
import java.util.Scanner;

public class CycleDirectedGraph
{
    public static void main(String[]args)
    {
        DirectedGraph g=new DirectedGraph(4);
        g.addEdge(0,2);
        g.addEdge(2,3);
        g.addEdge(3,0);
        g.addEdge(1,0);
        System.out.println(g.IsCycleDFS());
    }
}