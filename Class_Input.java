/**
 * @author Zubear Nassimi
 */
package ReadingFromTextFiles.Class;
import java.io.*;
import java.util.*;

public class Class_Input 
{
    public static void main(String[] args) throws IOException, ClassNotFoundException
    {
        File                metaData    = new File("people.bin");
        FileInputStream     stream      = new FileInputStream(metaData);
        ObjectInputStream   input       = new ObjectInputStream(stream);
        
        ArrayList<?>        objects     = (ArrayList<?>)(input.readObject());
        Person              person;
        
        for(Object object: objects)
        {
            person = (Person)object;    //object cast as person
            System.out.println(person.name + ": " + person.age);
        }
        
        input.close();
        stream.close();
        
    }
}

//class person already defined in output class. no need to implement
//here since in same folder.
