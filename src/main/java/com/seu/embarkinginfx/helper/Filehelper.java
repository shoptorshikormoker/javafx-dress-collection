package com.seu.embarkinginfx.helper;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class Filehelper {
        public void writeToFile(String filepath, String line) {
            try {
                RandomAccessFile raf = new RandomAccessFile(filepath, "rw");
                raf.seek(raf.length());
                raf.writeBytes(line + "\n");
            } catch (FileNotFoundException ex) {
                IO.println("File not found");
                ex.printStackTrace();
            } catch (IOException e) {
                IO.println("Error");
                e.printStackTrace();
            }
        }

    }



