abstract class Student{
    abstract  void marks();
    // System.out.println();
    
    
    }
    class Naba extends Student {
        
        @Override
        public void marks(){
            System.out.println ( "hello marks" );
        }
    }
    class Chandrashekar extends Naba {
       @Override
        public void marks(){
            System.out.println ( "helloo dfail" );
        }
    }
     public class HELLO
     {
        public static void main(String[] args) {
            Student obj = new Chandrashekar();
            // Student obj1 = new Naba();
          obj.marks();
          obj = new Naba();
        
            //   obj.marks();
        }
     }

