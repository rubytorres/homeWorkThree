package myArrayList;

import java.util.ArrayList;

public class CSArrayListBenchmark
{
    public static void main(String[] args) {
        int[] sizes = {100000, 500000, 800000, 1000000};
        int numGets = 100000;

        for(int N:sizes){
            //----------CSArrayList Append & Random Get-----------
            CSArrayList<Integer> list = new CSArrayList<>();
            //Append
            long start = System.nanoTime();
            for(int i = 0; i < N; i++){
                list.add(i);
            }
            long end = System.nanoTime();
            System.out.println("------N = " + N + "------\nCSArrayList");
            System.out.printf("Append: %.2f ms\n", (end - start) / 1e6);

            //Random Get
            start = System.nanoTime();
            for(int i = 0; i < numGets; i++){
                list.get((int)(Math.random() * N));
            }
            end = System.nanoTime();
            System.out.printf("Random Get: %.2f ms\n\n", (end - start) / 1e6);

            //----------JavaArrayList Append & Random Get-----------
            ArrayList<Integer> jList = new ArrayList<>();
            //Append
            start = System.nanoTime();
            for(int i = 0; i < N; i++){
                jList.add(i);

            }
            end = System.nanoTime();
            System.out.println("java.util.ArrayList");
            System.out.printf("Append: %.2f ms\n", (end - start) / 1e6);

            //Random Get
            start = System.nanoTime();
            for(int i = 0; i < numGets; i++){
                jList.get((int)(Math.random() * N));
            }
            end = System.nanoTime();
            System.out.printf("Random Get: %.2f ms\n\n", (end - start) / 1e6);

        }
    }
}
