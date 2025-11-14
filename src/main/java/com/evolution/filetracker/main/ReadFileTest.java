package com.evolution.filetracker.main;

import com.evolution.filetracker.FileHelper;
import lombok.SneakyThrows;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;

public class ReadFileTest {
//    @SneakyThrows
//    public static void main(String[] args) {
//        File file = new File("src\\main\\resources\\test-text-file.txt");
//        long fileLength = file.length();
//        System.out.println("file.length() " + fileLength);
//
//
//        Integer chunkSize = 4;
//
//        List<byte[]> chunks = new ArrayList<>();
//
//        long processed = 0;
//        try (FileInputStream targetStream = new FileInputStream(file)) {
//            while (true) {
//                if (processed >= fileLength) {
//                    break;
//                }
//                int chunkToProcess = chunkSize;
//                long leftOver = fileLength - processed;
//                if (leftOver < chunkToProcess) {
//                    chunkToProcess = Math.toIntExact(leftOver);
//                }
//
//                byte[] chunk = readFileChannel(targetStream, processed, chunkToProcess);
//                chunks.add(chunk);
//                processed = processed + chunk.length;
//            }
//        }
//
//        String restoredString = "";
//        for (byte[] chunk : chunks) {
//            restoredString = restoredString + new String(chunk);
//        }
//        System.out.println("restoredString");
//        System.out.println(restoredString.length());
//        System.out.println(restoredString);
//    }

    @SneakyThrows
    public static void main(String[] args) {
        FileHelper fileHelper = new FileHelper();

        File file = new File("src\\main\\resources\\test-text-file.txt");
        Integer chunkSize = 54;

        List<byte[]> chunks = fileHelper.read(file, chunkSize);


        String restoredString = "";
        for (byte[] chunk : chunks) {
            restoredString = restoredString + new String(chunk);
        }
        System.out.println("restoredString");
        System.out.println(restoredString.length());
        System.out.println(restoredString);
    }

    @SneakyThrows
    public static byte[] readFileChannel(FileInputStream inputStream, long skip, int take) {
        ByteBuffer buffer = ByteBuffer.allocate(take);
        FileChannel fileChannel = inputStream.getChannel();
        fileChannel.read(buffer, skip);
        return buffer.array();
    }

    @SneakyThrows
    public static byte[] read(InputStream inputStream, long skip, int take) {
        byte[] buffer = new byte[take];
        inputStream.skip(skip);
        inputStream.read(buffer, 0, take);
        return buffer;
    }
}
