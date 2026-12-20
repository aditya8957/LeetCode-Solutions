class Solution {

    public int[] findNse(int[] arr){
        int n = arr.length;
        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();
        
        for(int i = n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            if(st.isEmpty()) nse[i] = n;
            else   nse[i] = st.peek();

            st.push(i);
        }
        return nse;
    }

    public int[] findPse(int[] arr){
        int n = arr.length;
        int[] pse = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }
            if(st.isEmpty()) pse[i] = -1;
            else   pse[i] = st.peek();

            st.push(i);
        }
        return pse;
    }

    public long sumSubarrayMins(int[] arr) {

        int[] nse = findNse(arr);
        int[] pse = findPse(arr);

        long total = 0;
        // int mod = (int)(1e9 + 7);

        for(int i=0; i<arr.length; i++){

            long left = i - pse[i];
            long right = nse[i] - i;

           total = (total + (((left * right) ) * arr[i]) );
        }
        return total;
    }

    //
     public int[] findNge(int[] arr){
        int n = arr.length;
        int[] nge = new int[n];
        Stack<Integer> st = new Stack<>();
        
        for(int i = n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()] <= arr[i]){
                st.pop();
            }
            if(st.isEmpty()) nge[i] = n;
            else   nge[i] = st.peek();

            st.push(i);
        }
        return nge;
    }

    public int[] findPge(int[] arr){
        int n = arr.length;
        int[] pge = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] < arr[i]){
                st.pop();
            }
            if(st.isEmpty()) pge[i] = -1;
            else   pge[i] = st.peek();

            st.push(i);
        }
        return pge;
    }

    public long sumSubarrayMaxs(int[] arr) {

        int[] nge = findNge(arr);
        int[] pge = findPge(arr);

        long total = 0;
        // int mod = (int)(1e9 + 7);

        for(int i=0; i<arr.length; i++){

            long left = i - pge[i];
            long right = nge[i] - i;

            total = (total + (((left * right) ) * arr[i]));
        }
        return total;
    }

    public long subArrayRanges(int[] nums) {
        
        long ans = (long)sumSubarrayMaxs(nums) - (long)sumSubarrayMins(nums);
        return ans;
    }
}