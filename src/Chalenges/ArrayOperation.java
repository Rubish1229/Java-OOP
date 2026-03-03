package Chalenges;

public class ArrayOperation {
    private int numbers[];
    public ArrayOperation(int numbers[])
    {
        this.numbers=numbers;
    }

    public static class  Statistics{
        int numbers[];
        public Statistics(int numbers[])
        {
            this.numbers=numbers;
        }
    double mean()
    {
        double sum=0;
        for(int i : numbers){
            sum+=i;
        }
        return sum/numbers.length;
    }
    double median()
    {
        return 0;

    }

    }

    public static void main(String[] args) {
//        ArrayOperation a=new ArrayOperation(new int[]{1,2,3,4,5});
//        ArrayOperation.Statistics s=a.new Statistics();
         ArrayOperation.Statistics s=new ArrayOperation.Statistics(new int[]{1,2,3,4,5});
        System.out.println(s.mean());

    }
}
