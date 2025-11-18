package Queue;

public class ArrayImplementationOFqueue {
    public static class Queue{
        int f = -1;
        int r = -1;
        int size =0;
        int [] arr = new int[5];
        public void add(int val){
            if(r==arr.length-1){
                System.out.print("Queue is Full");
                return;
            }
            if(f==-1){
                f=0;
                r=0;
                arr[0]=val;
            }

            else{
                //arr[r+1]=val;
                //r++;
                arr[++r]=val;
            }
            size++;
        }



        public int remove(){
            if(size==0){
                System.out.print("Queue is Empty");
                return -1;
            }
            f++;
            size--;
            return arr[f-1];
        }

        public int peek(){
            if(size==0){
                System.out.print("Queue is empty");
                return -1;
            }
            return arr[f];
        }

        public void display(){
            if(size==0){
                System.out.print("Queue is Empty");
            }
            else {
                for (int i = f; i <= r; i++) {
                    System.out.print(arr[i] + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Queue qt = new Queue();
        qt.add(1);
        qt.add(6);
        qt.add(3);
        qt.add(7);
        qt.display();



        }
    }

