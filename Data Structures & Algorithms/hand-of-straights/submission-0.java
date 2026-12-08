class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        Map<Integer, Integer> freq = new HashMap<>();
        for(int i : hand){
            freq.put(i, freq.getOrDefault(i, 0) + 1);
        }

        Arrays.sort(hand);

        for(int num : hand){
            if(freq.get(num) > 0){
                for(int i = num; i < num + groupSize; i++){
                    if(freq.getOrDefault(i, 0) == 0) return false;
                    freq.put(i, freq.get(i) - 1);
                }
            }
        }
        return true;
    }
}
