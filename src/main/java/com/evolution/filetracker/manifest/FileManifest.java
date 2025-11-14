package com.evolution.filetracker.manifest;

import java.util.List;

public record FileManifest(String fileName, long size, List<ChunkManifest> chunkManifests) {
}
