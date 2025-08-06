/*task :- Create a class having three datamembers RollNo, Name, Age, also Create three Methods by_name(), by_age(),by_rollNo() to solved all objects in given order  */
package stringpack;
public class ObjectOrdering{
    private ObjectOrdering ObjectStorage[] = new ObjectOrdering[10];
    private int rollNo;
    private String name;
    private int age;
    static int index=0;
    
        public ObjectOrdering insert(int rollNo, String name, int age){
            ObjectOrdering ob = new ObjectOrdering();
            ob.rollNo=rollNo;
            ob.name = name;
            ob.age = age;
            return ob;
        }
        public ObjectOrdering[] Database(ObjectOrdering ob){
            ObjectStorage[index++]=ob;
            return ObjectStorage;
        }
        public void printFun(){
            for(int i=0; i<index; i++){
                System.out.println(i+1  +" "+ ObjectStorage[i] + "\n");
            }
        }

    public void byRoll(){
        for(int i=0; i<index-1; i++){
            for(int j=i+1; j<index; j++){
            if(ObjectStorage[i].rollNo > ObjectStorage[j].rollNo){
             ObjectOrdering temp = ObjectStorage[i];
             ObjectStorage[i] = ObjectStorage[j];
             ObjectStorage[j] = temp;   
            }
        }
    }
    }
    public void byName(){
        for(int i=0; i<index-1; i++){
        for(int j=i+1; j<index; j++){
        if(ObjectStorage[i].name.equals(ObjectStorage[j].name)){
         ObjectOrdering temp = ObjectStorage[i];
         ObjectStorage[i] = ObjectStorage[j];
         ObjectStorage[j] = temp;   
        }
    }}}
    public void byAge(){
        for(int i=0; i<index-1; i++){
            for(int j=i+1; j<index; j++){
            if(ObjectStorage[i].age > ObjectStorage[j].age){
             ObjectOrdering temp = ObjectStorage[i];
             ObjectStorage[i] = ObjectStorage[j];
             ObjectStorage[j] = temp;   
            }
        }
    }
    }
    public String toString(){
        return "RollNo : " + rollNo + " Name : " + name + " Age : " + age ;
    }
}
// public class Assignment {
//     public static void main (String args[]){
//         ObjectOrdering obj1 = new ObjectOrdering();
//         obj1.Database(obj1.insert(101, "Khushi", 21));
        
//         obj1.Database(obj1.insert(103, "Kiya", 25));
       
//         obj1.Database(obj1.insert(102, "Priya", 22));
//         obj1.Database(obj1.insert(105, "Rohit", 30));
//         obj1.Database(obj1.insert(104, "Niya", 28));
//         obj1.printFun();
//         obj1.byName();
//         obj1.printFun();
//         obj1.byRoll();
        
//     }
// }
