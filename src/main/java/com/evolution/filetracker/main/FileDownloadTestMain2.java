package com.evolution.filetracker.main;

import com.evolution.filetracker.FileHelper;
import com.evolution.filetracker.FileManifestBuilder;
import com.evolution.filetracker.ManifestBuilder;
import com.evolution.filetracker.ManifestChecker;
import com.evolution.filetracker.manifest.ChunkManifest;
import com.evolution.filetracker.manifest.FileManifest;
import com.evolution.filetracker.manifest.Manifest;
import lombok.SneakyThrows;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;

public class FileDownloadTestMain2 {
    private static final File TEST_HASH_DIRECTORY = new File("D:\\Test_hash");

    private static final File TEST_HASH_FILES_TO_SOURCE = new File("D:\\Test_hash_to_source");

    private static final File SOURCE_FILE = new File("D:\\Torrent\\3.Body.Problem.S01.2160p.NF.WEB-DL.H.265\\" +
            "3.Body.Problem.S01E02.Red.Coast.2160p.NF.WEB-DL.H.265.RGzsRutracker.mkv");

    private static final Integer CHUNK_SIZE_FACTOR = 16000000 * 100; // 1600mb

    @SneakyThrows
    public static void main(String[] args) {
        FileHelper fileHelper = new FileHelper();
        FileManifestBuilder fileManifestBuilder = new FileManifestBuilder(fileHelper);
        ManifestBuilder manifestBuilder = new ManifestBuilder(fileManifestBuilder);

        System.out.println("Creating manifest");
        Manifest manifest = manifestBuilder.build(SOURCE_FILE, CHUNK_SIZE_FACTOR);
        System.out.println("Creating manifest completed");

        FileManifest fileManifest = manifest.fileManifests().stream().findAny().orElseThrow();
        File hashFilesToSource = new File(TEST_HASH_FILES_TO_SOURCE, fileManifest.fileName());
        Files.createFile(hashFilesToSource.toPath());

        System.out.println("Creating file based on manifest");
        for (ChunkManifest chunkManifest : fileManifest.chunkManifests()) {
            System.out.println(String.format("Restoring... %s", chunkManifest.hash()));
            byte[] chunk = fileHelper.read(SOURCE_FILE, chunkManifest.startPosition(), chunkManifest.size());
            try (FileOutputStream stream = new FileOutputStream(hashFilesToSource, true)) {
                stream.write(chunk);
                stream.flush();
            }
        }
        System.out.println("Creating file based on manifest completed");

        String sourceFileSha256 = fileHelper.sha256(SOURCE_FILE);
        String hashFilesToSourceSha256 = fileHelper.sha256(hashFilesToSource);
        System.out.println("sourceFileSha256 " + sourceFileSha256);
        System.out.println("hashFilesToSourceSha256 " + hashFilesToSourceSha256);
        if (!hashFilesToSourceSha256.equals(sourceFileSha256)) {
            throw new RuntimeException("Hashes are not equal");
        }

        ManifestChecker manifestChecker = new ManifestChecker(fileHelper);
        manifestChecker.check(manifest, hashFilesToSource);
    }
}
