package Opgaver.Ser;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Storage<T> {

    public void saveObject(String fileName, T object) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileName);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(object);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public T readObject(String fileName) {
        T object;
        try {
            FileInputStream fileInputStream = new FileInputStream(fileName);
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            Object obj = objectInputStream.readObject();
            object = (T) obj;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return object;
    }
}