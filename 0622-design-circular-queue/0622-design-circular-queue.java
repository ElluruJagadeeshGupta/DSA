class MyCircularQueue {
      int[] arr;
      int front;
      int rear;
      int size;
      int k;
    public MyCircularQueue(int k) {
      this.k=k;
      arr=new int[k];
      front=0;
      rear=0;

    }
    
    public boolean enQueue(int value) {
      if (isFull())
      {
        return false;
      }
      else
      {
        int index=(front+size)%k;
        arr[index]=value;
        size++;
        return true;
      }
                             
    }
    
    public boolean deQueue() {
       if(isEmpty())
       {
        return false;
       }
       else
       {
        front=(front+1)%k;
        size--;
        return true;
       }
    }
    
    public int Front() {
     if(isEmpty())
     {
        return -1;
     }
     else
     {
        return arr[front];
     }
    }
    
    public int Rear() {
        if(isEmpty())
        {
            return -1;
        }
        else
        {
          return arr[(front+size-1)%k];
        }
       
    }
    
    public boolean isEmpty() {
        return size==0;
    }
    
    public boolean isFull() {
       return size==k;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */