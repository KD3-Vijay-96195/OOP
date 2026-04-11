package Q1;

public class Q1 {
	

	    public static <T extends Number> T findMin(T[] array) {
	        if (array == null || array.length == 0) {
	            throw new IllegalArgumentException("Array must not be null or empty");
	        }

	        T min = array[0];

	        for (int i = 1; i < array.length; i++) {
	            if (array[i].doubleValue() < min.doubleValue()) {
	                min = array[i];
	            }
	        }

	        return min;
	    }

	    public static void main(String[] args) {
	        Integer[] intArray = {5, 2, 9, 1, 3};
	        Double[] doubleArray = {2.5, 0.5, 3.7, 1.1};

	        System.out.println("Min Integer: " + findMin(intArray));
	        System.out.println("Min Double: " + findMin(doubleArray));
	    }

}
