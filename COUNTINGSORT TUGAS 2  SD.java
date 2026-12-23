public class COUNTINGSORTTUGAS2SD {
    public static void  COUNTINGSORTTUGAS2SD (int []arr)[
        int max = arr[0];
        for (int i =1; i < arr, length; i++){

            if (arr[i]> max)
            max = arr [i];
        }
        int[] count= new  int [max + 1];
        for (int i =0; i < arr,lenght; i++){
            count[arr [i] ]++;
        } 
        int index =0;

        for (int i = max; i >=0; i --){
            while (count [i] > 0){
                arr [index++] = i;
                count[i]--;
            }
        }
    ]

public static void main(string[]args){
    int[] data = {12,7,15,3,9,20,11,8};
    System.out.println("Datasebelum diurutkan :");
      for(int x : data)
      System.out.println(x+"");
      COUNTINGSORTTUGAS2SD(data);
      System.out.println("\nData setelah diurutkan (terbesar ke  terkecil:");
      for (int x : data)
      System.out.println(x  =  " " );
    }
}
