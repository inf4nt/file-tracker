package com.evolution.filetracker.main;

import com.evolution.filetracker.FileHelper;
import com.evolution.filetracker.FileManifestBuilder;
import com.evolution.filetracker.ManifestBuilder;
import com.evolution.filetracker.ManifestChecker;
import com.evolution.filetracker.manifest.ChunkManifest;
import com.evolution.filetracker.manifest.FileManifest;
import com.evolution.filetracker.manifest.Manifest;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.util.Arrays;

public class FileDownloaderTestMain {

    private static final File TEST_HASH_DIRECTORY = new File("D:\\Test_hash");

    private static final File TEST_HASH_FILES_TO_SOURCE = new File("D:\\Test_hash_to_source");

    private static final File SOURCE_FILE = new File("D:\\Torrent\\3.Body.Problem.S01.2160p.NF.WEB-DL.H.265\\" +
            "3.Body.Problem.S01E02.Red.Coast.2160p.NF.WEB-DL.H.265.RGzsRutracker.mkv");

    //        Integer chunkSize = 16000000; // 16mb
//        Integer chunkSize = 16000000 * 100; // 1600mb
    private static final Integer CHUNK_SIZE_FACTOR = 16000000 * 100; // 1600mb

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @SneakyThrows
    public static void main(String[] args) {
//        Manifest manifest = publishFiles();

        Manifest manifest = buildManifest();
        File sourceFileFromHashes = hashFilesToFile(manifest);
        checkFileByManifest(manifest, sourceFileFromHashes);
    }

    @SneakyThrows
    public static File hashFilesToFile(Manifest manifest) {
        FileManifest fileManifest = manifest.fileManifests().stream().findAny().orElseThrow();

        File sourceFileFromHashes = new File(TEST_HASH_FILES_TO_SOURCE, fileManifest.fileName());
        if (sourceFileFromHashes.exists()) {
            System.out.println("Already exists " + sourceFileFromHashes.toPath());
            return sourceFileFromHashes;
        }

        Files.createFile(sourceFileFromHashes.toPath());

        for (ChunkManifest chunkManifest : fileManifest.chunkManifests()) {
            String hash = chunkManifest.hash();
            File fileHash = Arrays.stream(TEST_HASH_DIRECTORY.listFiles())
                    .filter(it -> it.getName().equals(hash))
                    .findAny()
                    .orElseThrow();

            byte[] bytes = readFileToBytes(fileHash);

            try (FileOutputStream stream = new FileOutputStream(sourceFileFromHashes, true)) {
                stream.write(bytes);
                stream.flush();
            }
        }
        return sourceFileFromHashes;
    }

    @SneakyThrows
    public static byte[] readFileToBytes(File file) {
        try (FileInputStream fis = new FileInputStream(file)) {

            long fileLength = file.length();

            byte[] result = new byte[(int) fileLength];
            byte[] buffer = new byte[8192]; // 8 KB буфер
            int offset = 0;
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                System.arraycopy(buffer, 0, result, offset, bytesRead);
                offset += bytesRead;
            }

            return result;
        }
    }

    @SneakyThrows
    public static Manifest publishFiles() {
        System.out.println("publishFiles");
        FileHelper fileHelper = new FileHelper();
        FileManifestBuilder fileManifestBuilder = new FileManifestBuilder(fileHelper);
        ManifestBuilder manifestBuilder = new ManifestBuilder(fileManifestBuilder);

        Manifest manifest = manifestBuilder.build(SOURCE_FILE, CHUNK_SIZE_FACTOR);
        FileManifest fileManifest = manifest.fileManifests().stream().findAny().orElseThrow();

        for (ChunkManifest chunkManifest : fileManifest.chunkManifests()) {
            byte[] chunk = fileHelper.read(SOURCE_FILE, chunkManifest.startPosition(), chunkManifest.size());

            File fileHash = new File(TEST_HASH_DIRECTORY, chunkManifest.hash());
            Files.createFile(fileHash.toPath());

            try (FileOutputStream stream = new FileOutputStream(fileHash)) {
                stream.write(chunk);
            }
        }

        return manifest;
    }

    @SneakyThrows
    public static Manifest buildManifest() {
        System.out.println("buildManifest");
        FileHelper fileHelper = new FileHelper();
        FileManifestBuilder fileManifestBuilder = new FileManifestBuilder(fileHelper);
        ManifestBuilder manifestBuilder = new ManifestBuilder(fileManifestBuilder);

        return manifestBuilder.build(SOURCE_FILE, CHUNK_SIZE_FACTOR);
    }

    public static void checkFileByManifest(Manifest manifest, File file) {
        System.out.println("checkFileByManifest");
        ManifestChecker manifestChecker = new ManifestChecker(new FileHelper());
        manifestChecker.check(manifest, file);
    }
}
