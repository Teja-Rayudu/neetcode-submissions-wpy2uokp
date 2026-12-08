class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0) return false;
        Map<Integer, Integer> freq = new HashMap<>();
        for(int i : hand){
            freq.put(i, freq.getOrDefault(i, 0) + 1);
        }

        Arrays.sort(hand);

        for(int num : hand){
            int start = num;
            while(freq.getOrDefault(start - 1, 0) > 0) start--;
            while(start <= num){
                while(freq.getOrDefault(start, 0) > 0){ 
                    for(int i = num; i < num + groupSize; i++){
                        if(freq.getOrDefault(i, 0) == 0) return false;
                        freq.put(i, freq.get(i) - 1);
                    }
                }
                start++;
            }
        }
        return true;
    }
}
