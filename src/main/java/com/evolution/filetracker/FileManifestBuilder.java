package com.evolution.filetracker;

import com.evolution.filetracker.manifest.ChunkManifest;
import com.evolution.filetracker.manifest.FileManifest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Component
public class FileManifestBuilder {

    private final FileHelper fileHelper;

    @Autowired
    public FileManifestBuilder(FileHelper fileHelper) {
        this.fileHelper = fileHelper;
    }

    public FileManifest build(File file, int chunkSizeFactor) {
        if (!file.exists() || file.isDirectory()) {
            throw new UnsupportedOperationException();
        }

        long fileLength = file.length();
        String fileName = file.getName();
        List<ChunkManifest> chunkManifests = new ArrayList<>();
        FileManifest fileManifest = new FileManifest(fileName, fileLength, chunkManifests);

        fileHelper.read(file, chunkSizeFactor, chunkContainer -> {
            byte[] data = chunkContainer.data();
            int chunkSize = data.length;
            String hash = fileHelper.sha256(data);
            ChunkManifest chunkManifest = new ChunkManifest(
                    chunkContainer.from(),
                    chunkContainer.to(),
                    chunkSize,
                    hash
            );
            chunkManifests.add(chunkManifest);
        });

        return fileManifest;
    }
}
