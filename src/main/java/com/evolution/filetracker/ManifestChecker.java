package com.evolution.filetracker;

import com.evolution.filetracker.manifest.ChunkManifest;
import com.evolution.filetracker.manifest.FileManifest;
import com.evolution.filetracker.manifest.Manifest;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileInputStream;

@Component
public class ManifestChecker {

    private final FileHelper fileHelper;

    @Autowired
    public ManifestChecker(FileHelper fileHelper) {
        this.fileHelper = fileHelper;
    }

    @SneakyThrows
    public void check(Manifest manifest, File file) {
        FileManifest fileManifest = manifest.fileManifests().stream().findAny().orElseThrow();

        for (ChunkManifest chunkManifest : fileManifest.chunkManifests()) {
            try (FileInputStream fileInputStream = new FileInputStream(file)) {
                byte[] fileChunk = fileHelper.readBytes(fileInputStream, chunkManifest.startPosition(), chunkManifest.size());
                String hashSha256 = fileHelper.sha256(fileChunk);
                if (!hashSha256.equals(chunkManifest.hash())) {
                    throw new RuntimeException(
                            String.format("Expected hash %s actual %s", chunkManifest.hash(), hashSha256)
                    );
                }
            }
        }
    }
}
