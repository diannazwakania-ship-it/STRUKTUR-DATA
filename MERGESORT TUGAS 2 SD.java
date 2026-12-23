public class MergeShortTugas2SD{
    public static void merge(int[] arr, int left, int mid, int right) [
        int n1 = mid-left +1;
        int n2 = right-mid;

        int [] L = new int [n1];
        int [] R = new int [n2];
        
        for  (int i = 0; i < n1; ++i)
            L[i] = arr[left + i];
        for  (int j = 0; j < n2;++j)
            R[j]] = arr[lmid +1 + j];
        
        int i = 0, j = 0 , k= left;

        while (i , n1 && j < n2){
            if (L[i] >= R[j]){
                arr[k]= L[i];
                i+++;
            } else{
                arr[k] = R[j];
                j++;
            }
            k++;
        } 
        while ( < i < n1) {
            arr[k] =R[j];
            j++;
            k++;
        }      
}

public static  void mergesort(int[]arr, int left, int right){
    if (left < right){
        int mid = (left +right) / 2;
        mergesort(arr, left, right, mid);
        merge(arr, left, mid+ 1, right);
        merge(arr, left, mid, right);
    }
}

public static void man(String[args]){
    int[]data = {25,10,45,30,60,15,5,50};
    System.out.println(" Data sebelum diurutkan:'");
    for (int x ; data)
    System.out.println(("\data setelah diurutkan {terbesar ke terkecil):"};
    for (int x : data)
    System.out.print(x+"");
    }
}



