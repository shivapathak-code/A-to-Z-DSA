package Graph;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

// represation of graph in form of adjancy matrix;
public class Graph {
    int adjMatrix[][];
     List<List<Integer>>  adjList;
    Graph(int nodes)
    {
        adjMatrix = new int[nodes][nodes];
        adjList = new ArrayList<>();
        for(int i = 0;i<nodes;i++ )
        {
            adjList.add(new ArrayList<>());
        }
    }
    public void addEdegeinMatrix(int edges[][], boolean isDirected)
    {
        for(int edge[] : edges)
        {
            int u = edge[0];
            int v = edge[1];

            if(isDirected)
            {
                adjMatrix[u][v] = 1;
            }
            else
            {
                adjMatrix[u][v] = 1;
                adjMatrix[v][u] = 1;
            }
        }
    }

    public void addEdegeinList(int edges[][], boolean isDirected)
    {
        for(int edge[] : edges)
        {
            int u = edge[0];
            int v = edge[1];

            if(isDirected)
            {
                adjList.get(u).add(v);
            }
            else
            {
                adjList.get(u).add(v);
                adjList.get(v).add(u);
            }
        }
    }

    public void addEdegewithweightinMatrix(int edges[][], boolean isDirected)
    {
        for(int edge[] : edges)
        {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            if(isDirected)
            {
                adjMatrix[u][v] = w;
            }
            else
            {
                adjMatrix[u][v] = w;
                adjMatrix[v][u] = w;
            }
        }
    }
    public void PrintMatrix()
    {
        for(int i = 0;i<adjMatrix.length;i++)
        {
            System.out.print("rows ->" + i + " ");
            for(int j =0;j<adjMatrix[i].length;j++)
            {
                System.out.print(adjMatrix[i][j] + ",");
            }
            System.out.println();
        }
    }
    public void printList()
    {
        for(int i = 0;i<adjList.size();i++)
        {
            System.out.print(i + " -> ");
            System.out.print("[");
            for(int j = 0;j<adjList.get(i).size();j++)
            {
                System.out.print(adjList.get(i).get(j));
                if(j!=adjList.get(i).size()-1)
                {
                    System.out.print(",");
                }
            }
            System.out.print("]");
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
//        int edges[][] = {{0 , 2} , {0 , 1} , {1 , 3}};
//        int nodes = 4;
//        Graph graph = new Graph(nodes);
//        graph.addEdegeinMatrix(edges , false);
//        graph.PrintMatrix();
//
//        System.out.println("second matrix");
//        Graph graph1 = new Graph(nodes);
//        graph1.addEdegeinMatrix(edges , true);
//        graph1.PrintMatrix();

//        int edges[][] = {{0 , 2 , 10} , {0 , 1 , 20} , {1 , 3 , 30}};
//        int nodes = 4;
//
//        System.out.println("weigthed undirected graph");
//        Graph graph = new Graph(nodes);
//        graph.addEdegewithweightinMatrix(edges , false);
//        graph.PrintMatrix();
//
//
//        System.out.println("weigthed directed graph");
//        Graph graph1 = new Graph(nodes);
//        graph1.addEdegewithweightinMatrix(edges , true);
//        graph1.PrintMatrix();

        int edges[][] = {{0 , 2 , 10} , {0 , 1 , 20} , {1 , 3 , 30}};
        int nodes = 4;

        System.out.println("weigthed undirected graph");
        Graph graph = new Graph(nodes);
        graph.addEdegeinList(edges , false);
        graph.printList();


        System.out.println("weigthed directed graph");
        Graph graph1 = new Graph(nodes);
        graph1.addEdegeinList(edges , true);
        graph1.printList();




    }
}
