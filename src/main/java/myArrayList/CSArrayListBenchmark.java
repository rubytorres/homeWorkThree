package myArrayList;

import java.util.ArrayList;

public class CSArrayListBenchmark
{
    public static void main(String[] args) {
        int[] sizes = {100000, 500000, 1000000};
        int numGets = 100000;

        for(int num: sizes){

            //----------CSArrayList Append & Random Get-----------
            CSArrayList<Integer> list = new CSArrayList<>();
            long start = System.nanoTime();
            for(int i = 0; i < num; i++){
                list.add(i);
            }
            long end = System.nanoTime();
            System.out.println("CSArrayList");
            System.out.println("Append: " + (end - start) / 1e6 + " ms");

            start = System.nanoTime();
            for(int i = 0; i < numGets; i++){
                list.get((int)(Math.random() * num));
            }
            end = System.nanoTime();
            System.out.println("Random get: " + (end - start) / 1e6 + " ms");

            //----------JavaArrayList Append & Random Get-----------
            ArrayList<Integer> jList = new ArrayList<>();
            start = System.nanoTime();
            for(int i = 0; i < num; i++){
                jList.add(i);

            }
            end = System.nanoTime();
            System.out.println("Append: " + (end - start) / 1e6 + " ms");

            start = System.nanoTime();
            for(int i = 0; i < numGets; i++){
                jList.get((int)(Math.random() * num));
            }
            end = System.nanoTime();
            System.out.println("Random get: " + (end - start) / 1e6 + " ms");
        }
    }
}
