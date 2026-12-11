class Solution{
    public int[] sortArray(int[] nums){
        mergeSort(nums,0,nums.length-1);
        return nums;
}
    void mergeSort(int arr[],int left,int right){
        if(left<right){
            int mid=(left+right)/2;
            mergeSort(arr, left,mid);
            mergeSort(arr,mid+1,right);
            merge(arr, left,mid ,right);
    }
}
    void merge(int arr[],int left,int mid,int right){
        int a[]=new int[mid- left+1];
        int b[]=new int[right- mid];
        for(int i=0;i<a.length;i++){
            a[i]=arr[left +i];
}
        for(int j=0;j<b.length; j++) {
            b[j]=arr[mid +1+j];
    }
        int i=0,j=0,k=left;
        while (i<a.length && j<b.length){
            if (a[i]<=b[j]){
                arr[k]=a[i];
                i++;
            }else{
                arr[k]=b[j];
                j++;
            }
            k++;
    }
        while(i<a.length){
            arr[k]=a[i];
            i++;
            k++;
        }
        while(j<b.length){
            arr[k]=b[j];
            j++;
            k++;
        }
        }
}
