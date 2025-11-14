package com.evolution.filetracker;

import com.evolution.filetracker.manifest.FileManifest;
import com.evolution.filetracker.manifest.Manifest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.List;

@Component
public class ManifestBuilder {

    private final FileManifestBuilder fileManifestBuilder;

    @Autowired
    public ManifestBuilder(FileManifestBuilder fileManifestBuilder) {
        this.fileManifestBuilder = fileManifestBuilder;
    }

    public Manifest build(File file, Integer chunkSizeFactor) {
        if (!file.exists()) {
            throw new UnsupportedOperationException();
        }
        FileManifest fileManifest = fileManifestBuilder.build(file, chunkSizeFactor);
        return new Manifest(file.getName(), null, file.length(), List.of(fileManifest));
    }
}
