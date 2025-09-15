

public class stack {
    private int Capacity=1024;
    private int size=0;
    private String[] data=new String[Capacity];

    public void setCapacity(int CapacitySize){
          this.Capacity=CapacitySize;
          data=new String[CapacitySize];
    };
    
    public void setSize(int inputSize){
        this.size=inputSize;
    }
    public int getSize(){
        return this.size;
    }
    public void printData(int index){
        System.out.println(this.data[index]);
    } 
    public stack(int CapacitySize){
        setCapacity(CapacitySize);
    };
    public void push(String value){
        this.data[size]=value;
        this.size++;
    }
    public String pop(){
       String popData=data[size];
       this.size--;
       return popData;
    }
    public void printStack(){
        System.out.println("---------start----------");
        for(int i=0;i<this.size;i++){
            System.out.println(this.data[i]+"<--"+i);
        }
        System.out.println("----------end---------");
        System.out.println("");
    }
    public void eval(){
        if(this.data[size-1]=="+"){
           /*this.pop();
           this.data[this.size-1]=this.data[this.size-1]+this.data[this.size];
           this.pop();*/
           this.pop();
           //System.out.println(this.data[this.size]);
           //System.out.println(this.data[this.size-1]);
           //System.out.println(this.data[this.size-2]);
           int number1= Integer.parseInt(this.data[this.size-1]);
           int number2= Integer.parseInt(this.data[this.size-2]);
           number2+=number1;
           this.data[this.size-2]=Integer.toString(number2);
           this.pop();
           //this.pop();
           //System.out.println(this.data[this.size]);
        }
        else if(this.data[size-1]=="-"){
           /*this.pop();
           this.data[this.size-1]=this.data[this.size-1]+this.data[this.size];
           this.pop();*/
           this.pop();
           //System.out.println(this.data[this.size]);
           //System.out.println(this.data[this.size-1]);
           //System.out.println(this.data[this.size-2]);
           int number1= Integer.parseInt(this.data[this.size-1]);
           int number2= Integer.parseInt(this.data[this.size-2]);
           number2-=number1;
           this.data[this.size-2]=Integer.toString(number2);
           this.pop();
           //this.pop();
           //System.out.println(this.data[this.size]);
        }
          else if(this.data[size-1]=="/"){
           /*this.pop();
           this.data[this.size-1]=this.data[this.size-1]+this.data[this.size];
           this.pop();*/
           this.pop();
           //System.out.println(this.data[this.size]);
           //System.out.println(this.data[this.size-1]);
           //System.out.println(this.data[this.size-2]);
           int number1= Integer.parseInt(this.data[this.size-1]);
           int number2= Integer.parseInt(this.data[this.size-2]);
           number2/=number1;
           this.data[this.size-2]=Integer.toString(number2);
           this.pop();
           //this.pop();
           //System.out.println(this.data[this.size]);
        }
        else if(this.data[size-1]=="*"){
           /*this.pop();
           this.data[this.size-1]=this.data[this.size-1]+this.data[this.size];
           this.pop();*/
           this.pop();
           //System.out.println(this.data[this.size]);
           //System.out.println(this.data[this.size-1]);
           //System.out.println(this.data[this.size-2]);
           int number1= Integer.parseInt(this.data[this.size-1]);
           int number2= Integer.parseInt(this.data[this.size-2]);
           number2*=number1;
           this.data[this.size-2]=Integer.toString(number2);
           this.pop();
           //this.pop();
           //System.out.println(this.data[this.size]);
        }
        else if(this.data[size-1]=="mod"){
           /*this.pop();
           this.data[this.size-1]=this.data[this.size-1]+this.data[this.size];
           this.pop();*/
           this.pop();
           //System.out.println(this.data[this.size]);
           //System.out.println(this.data[this.size-1]);
           //System.out.println(this.data[this.size-2]);
           int number1= Integer.parseInt(this.data[this.size-1]);
           int number2= Integer.parseInt(this.data[this.size-2]);
           number2%=number1;
           this.data[this.size-2]=Integer.toString(number2);
           this.pop();
           //this.pop();
           //System.out.println(this.data[this.size]);
        }
    }

    public static void main(String[] args){
        stack s=new stack(1024);
        s.push("1");
        s.push("2");
        s.push("+");
        s.printStack();
        //s.printStack();
        //s.printData(s.getSize()-1);
        //s.printStack();
        s.eval();
        s.printStack();
        s.push("1");
        s.push("-");
        s.printStack();
        s.eval();
        s.printStack();
        //s.printStack();
        s.push("3");
        s.printStack();
        s.push("*");
        s.eval();
        s.printStack();
    }

}
