public class Bubblesort {
    public static void main(String [] args){

int [] arr={5,10,15,4,95,8};

for (int i = 0; i <arr.length-1; i++) {
boolean swap=false;

for(int j=0;j<arr.length-1-i;j++){
    if(arr[j]>arr[j+1]){
        int temp=arr[j];
        arr[j]=arr[j+1];
        arr[j+1]=temp;
        swap=true;

    }
    if(!swap){
        break;
    }
}
}
for(int i=0;i<arr.length;i++){
    System.out.println(arr[i]);

    
}



    }
    
}
