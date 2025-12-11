    public class Array {
        public static void main(String[] args) {
            // array of size 5 with primitive int type
            int[] nums = new int[5];
            // can fill in the array with values manually after creation
            nums[0] = 1;
            nums[1] = 2;
            nums[2] = 3;
            nums[3] = 4;
            nums[4] = 5;

            // Trying to add a 6th number throws an error because the array can't grow
            // nums[5] = 6; // Uncomment to see ArrayIndexOutOfBoundsException
            // we would need to create a new array of size 6 and copy the values over

            // can also fill in the array with values at the time of creation
            int[] nums2 = {1, 2, 3, 4, 5};

            // can only create arrays of objects
            String[] names = new String[5];
            names[0] = "Daniel";

            // can't use enhanced for-loops with arrays
            // for (String name : names) {
            //     System.out.println(name);
            // }
        }
    }