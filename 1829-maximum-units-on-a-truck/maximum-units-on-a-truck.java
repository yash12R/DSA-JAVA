class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        
        Arrays.sort(boxTypes, (a, b) ->
            Integer.compare(b[1], a[1]));

            int totalVal=0;

             for (int i = 0; i < boxTypes.length; i++) {

                    int boxes = boxTypes[i][0];
                     int units = boxTypes[i][1];

                      if (boxes <= truckSize) {
                totalVal += boxes * units;
                truckSize -= boxes;
            }
             else {
                totalVal += units * truckSize;
                break;
            }
        }

        return totalVal;

    }
}