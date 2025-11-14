package com.evolution.filetracker.main;

import com.evolution.filetracker.FileHelper;
import com.evolution.filetracker.FileManifestBuilder;
import com.evolution.filetracker.manifest.ChunkManifest;
import com.evolution.filetracker.manifest.FileManifest;

import java.io.File;

public class FileManifestBuilderTest {
    public static void main(String[] args) {
        FileHelper fileHelper = new FileHelper();
        FileManifestBuilder fileManifestBuilder = new FileManifestBuilder(fileHelper);

//        File file = new File("src\\main\\resources\\test-text-file.txt");
//        Integer chunkSize = 10;
        File file = new File("D:\\Torrent\\3.Body.Problem.S01.2160p.NF.WEB-DL.H.265\\" +
                "3.Body.Problem.S01E01.Countdown.2160p.NF.WEB-DL.H.265.RGzsRutracker.mkv");
//        Integer chunkSize = 16000000; // 16mb
        Integer chunkSize = 16000000 * 100; // 1600mb

        FileManifest fileManifest = fileManifestBuilder.build(file, chunkSize);
        System.out.println(fileManifest);

        ChunkManifest chunkManifest = fileManifest.chunkManifests().get(3);
        byte[] bytes = fileHelper.read(file, chunkManifest.startPosition(), chunkManifest.size());
        String hash = fileHelper.sha256(bytes);

        System.out.println();
    }
}
