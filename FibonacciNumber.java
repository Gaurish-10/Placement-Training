class Solution {
    public int fib(int n) {
        if(n<=0){
            return 0;
        }
        ArrayList<Integer>fibo = new ArrayList<>();
        fibo.add(0);
        fibo.add(1);
        for(int i = 2 ; i<=n ; i++){
            fibo.add(fibo.get(i-1)+fibo.get(i-2));
        }
        return fibo.get(n);
    }
}
