import java.util.ArrayList;
public class vertex {

    private String data;
    private ArrayList<Edge> edges;

    public String getData() {
        return this.data;
    }

    public vertex(String inputData){
        this.data=inputData;
        this.edges=new ArrayList<Edge>();
    }
    public void addEdge(vertex end,Integer weight){
        this.edges.add(new Edge(end, end, weight));
    }
    public void removeEdge(vertex end){
        this.edges.removeIf(edge -> edge.getEnd().equals(end));
    }

    // Define the Edge class
    class Edge {
        // Add fields and methods as needed

        private vertex start;
        private vertex end;
        private Integer weight;

        public Edge(vertex start,vertex end,Integer weight){
            this.start=start;
            this.end=end;
            this.weight=weight;
        }
        public vertex getStart(){
            return this.start;
        }
        public vertex getEnd(){
            return this.end;
        }
        public Integer getWeight(){
            return this.weight;
        }

    }
    //graph

    public static class Graph{
        private ArrayList<vertex> vertices;
        private Boolean isWeighted;
        private Boolean isDirected;
        
        public Graph(boolean inputIsWeighted,boolean inputIsDirected){
            this.vertices=new ArrayList<vertex>();
            this.isWeighted=inputIsWeighted;
            this.isDirected=inputIsDirected;
        }

        public vertex addvertex(String data){
            vertex newvertex= new vertex(data);
            this.vertices.add(newvertex);
            return newvertex;
        }
        public void addEdge(vertex vertex1,vertex vertex2, Integer weight){
            if(!this.isWeighted){
                weight=null;
            }
            vertex1.addEdge(vertex2,weight);
            if(!this.isDirected){
                vertex2.addEdge(vertex2, weight);
            }
        }
        public void removeEdge(vertex vertex1,vertex vertex2){
          vertex1.removeEdge(vertex2);
          if(!this.isDirected){
            vertex2.removeEdge(vertex2);
          }
        }
        public void removeVertex(vertex vertex){
            this.vertices.remove(vertex);
        }

        public ArrayList<vertex> getVertices(){
            return this.vertices;
        
        }
        public boolean isWeighted(){
            return this.isWeighted;
        }
        public boolean isDirected(){
            return this.isDirected;

        }
        public vertex getvertexByValue(String value){
            for(vertex v:this.vertices){
                if(v.getData()==value){
                    return v;
                }
            }
            return null;
        }
    }

    public static void main(String[] args){
        Graph busNetwork = new Graph(true, true);
        vertex cliftonStation = busNetwork.addvertex("Clifton");
        vertex capeMayStation = busNetwork.addvertex("Cape May");

        busNetwork.addEdge(cliftonStation, capeMayStation, 1000);

        // busNetwork.print(); // Uncomment if you implement a print method
    }
    
}
