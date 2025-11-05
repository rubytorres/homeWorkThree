#CSArrayList Homework Three Report

## Complexity Summary
As N increased, the append time values became bigger. Initially, the append time values I got from my Arraylist were higher than Java's Arraylist. However, as N increased, the append time values from CSArrayList became lower, so Java’s values were higher. As N increased, the random get time values also decreased. In this case, the values from both Arraylists were similar to one another. There was a spike when N = 800,000 but the next value followed the pattern of higher or lower time values. Overall, Java’s Arraylist produced lower times and was quicker than CSArrayList. Therefore, it is more efficient, and it performs append and random access operations better than CSArrayList.

## Observed Benchmark Times

| N (size)  | CSArrayList Append (ms) | CSArrayList Random Get (ms) | ArrayList Append (ms) | ArrayList Random Get (ms) |
|-----------|-------------------------|-----------------------------|-----------------------|---------------------------|
| 100,000   | 5.15                    | 3.56                        | 1.31                  | 2.41                      |
| 500,000   | 7.08                    | 2.00                        | 5.16                  | 3.09                      |
| 800,000   | 8.16                    | 1.60                        | 40.07                 | 6.98                      |
| 1,000,000 | 7.84                    | 1.59                        | 8.53                  | 1.59                      |



## Design Decisions and PitFall
Firstly, Part A was the easiest to complete because the methods I had to implement were familiar to me. As for Part B, I still didn’t fully understand the fail-fast concept, so I went to look at the slides posted on canvas again. For Part C, I didn’t know how to efficiently shift all of the theData array elements before adding the c elements in the array. Later, I figured out I could use the arraycopy() method and a method from Part A to complete Part C.
Overall, I spent most of my time doing Part E and the benchmark. I got a lot of warnings throughout the whole working process, especially while I was doing the benchmark, so I was careful and looked at whether they were serious or not. In total, there were a lot of challenges but I tried my best to complete each Part, although I may not have included the most efficient solutions. 
    
