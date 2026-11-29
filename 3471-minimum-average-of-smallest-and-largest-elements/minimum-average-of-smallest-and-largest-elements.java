class Solution {
    public double minimumAverage(int[] nums) {
        double[] ave = new double[nums.length/2];
        ArrayList<Integer> result = new ArrayList<>();
        for(int num:nums){
            result.add(num);
        }
        for(int i=0; i<nums.length/2; i++){

            int min = Collections.min(result);
            int max = Collections.max(result);
            ave[i] = (min + max)/2.0;
            result.remove(Integer.valueOf(min));
            result.remove(Integer.valueOf(max));
        }
        double minave = ave[0];
        for(int i=1;i<ave.length;i++){
            if(minave > ave[i]){
                minave = ave[i];
            }
        }
         return minave; 
        }
    }
    