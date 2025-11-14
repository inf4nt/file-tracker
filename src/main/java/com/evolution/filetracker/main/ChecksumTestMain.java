package com.evolution.filetracker.main;

import com.evolution.filetracker.FileHelper;
import lombok.SneakyThrows;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ChecksumTestMain {
    @SneakyThrows
    public static void main(String[] args) {
        File file = new File("src\\main\\resources\\test-text-file.txt");
        Integer chunkSize = 20;

        FileHelper fileHelper = new FileHelper();
        List<byte[]> chunks = fileHelper.read(file, chunkSize);

        Map<String, byte[]> chunksManifest = new LinkedHashMap<>();
        for (byte[] chunk : chunks) {
            String sha256 = fileHelper.sha256(chunk);
            chunksManifest.put(sha256, chunk);
        }

        System.out.println();

    }
}
