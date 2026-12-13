package Heaps;
import java.util.PriorityQueue;

//Priority  Queue
// add() = O(logn)
// remove() = O(logn)
// peek()  = O(1)


public class h0 {

    //Priority queue objects
    static class Student implements Comparable<Student>{
        String name;
        int rank;

        public Student(String name ,int rank){
            this.name =name;
            this.rank =rank;
        }

        @Override
        public int compareTo(Student s2){
            return this.rank - s2.rank ;
        }    
    }
    public static void main(String[] args) {
        //PriorityQueue<Integer> pq=new PriorityQueue<>();
       // PriorityQueue<Student> pq=new PriorityQueue<>(Comparator.reverseOrder());
       PriorityQueue<Student> pq=new PriorityQueue<>();

        pq.add(new Student("A",123));
        pq.add(new Student("B",23));
        pq.add(new Student("C",3));
        pq.add(new Student("D",1));

        while(!pq.isEmpty()){
            System.out.println(pq.peek().name +"--> "+pq.peek().rank);
            pq.remove() ;
        }
    }
}
