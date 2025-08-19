public class ErrorProne{
    public void riskyMethod() {
        int x = 10 / 0; // Division by zero error
        Object obj = null;
        obj.toString(); // Null pointer exception risk
    }

    public void emptyCatchBlock() {
        try {
            int[] arr = new int[5];
            System.out.println(arr[10]); // ArrayIndexOutOfBoundsException
        } catch (Exception e) {
            // Bad practice: Empty catch block
        }
    }
}