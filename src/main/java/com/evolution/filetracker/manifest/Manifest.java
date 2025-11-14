package com.evolution.filetracker.manifest;

import java.util.List;

public record Manifest(String manifestName, String hash, Long size, List<FileManifest> fileManifests) {
}
