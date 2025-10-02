class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int count = 0, len = people.length;
        int left = 0, right = len - 1;
        while(left <= right)
        {
            int sum = people[left] + people[right];
            if(sum <= limit)
            {
                count++;
                left++;
                right--;
            }
            else
            {
                count++;
                right--;
            }
        }
        return count;
    }
}
