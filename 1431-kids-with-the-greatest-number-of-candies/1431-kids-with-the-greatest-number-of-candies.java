class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> ls =new ArrayList<>();
        // first we find the student with the maximum candis-
       int max=0;
       int n=candies.length;
       for(int i=0;i<n;i++){
        if(candies[i]>candies[max]){
            max=i;
        }
       }
        // now we have the index of the child with the max candis.
        // we add extra to all and check the condition - 
       
       for(int i=0;i<n;i++){
        if(candies[i]+extraCandies >= candies[max]){
           ls.add(true);
        }else{
            ls.add(false);
        }
       }
        return ls;
    }
}