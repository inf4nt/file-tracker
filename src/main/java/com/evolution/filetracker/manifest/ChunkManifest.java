package com.evolution.filetracker.manifest;

public record ChunkManifest(Long startPosition, Long endPosition, Integer size, String hash) {
}
