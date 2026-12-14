class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int dis[]=new int[speed.length];
        Stack<Double> stack=new Stack<>();
        HashMap<Integer,Double> map = new HashMap<>();
        for(int i=0; i<speed.length;i++){
            int diff= target-position[i];
            double time=(double)diff/speed[i];
            dis[i]=diff;
            map.put(diff,time);
        }
        Arrays.sort(dis);
        for(int i=0; i<dis.length;i++){
            double time = map.get(dis[i]);
            if(stack.isEmpty()){
                stack.push(time);
            }else if(time>stack.peek()){
                stack.push(time);
            }
        }
        return stack.size();
        
    }
}
