public class zad7 {

    public static void parseAt(String[] arr, int index) {
        try{
            int n = Integer.parseInt(arr[index]);
            System.out.println("Res:" + n);
        }catch (NumberFormatException | IndexOutOfBoundsException e){
            System.out.println("Format, albo index: " + e.getMessage());
        }


    }
    static void main(String[] args) {
        String[] data = {"10", "abc"};
        parseAt(data, 0);
        parseAt(data, 1);
        parseAt(data, 2);
    }
}


