//package com.evolution.filetracker.main;
//
//import com.evolution.filetracker.manifest.ChunkManifest;
//import com.evolution.filetracker.manifest.FileManifest;
//import com.evolution.filetracker.manifest.Manifest;
//
//import java.util.List;
//
//public class ManifestMain_Test {
//    public static void main(String[] args) {
//        Manifest manifest = new Manifest(
//                "cyberpunk-2077-1.87.4.exe",
//                "MMMM",
//                "10.1 GB",
//                List.of(
//                        new FileManifest(
//                                "data1.bin",
//                                555,
//                                List.of(
//                                        new ChunkManifest(
//                                                1L,
//                                                10,
//                                                1,
//                                                "CM_1"
//                                        ),
//                                        new ChunkManifest(
//                                                10,
//                                                20,
//                                                "2.5 GB",
//                                                "CM_2"
//                                        )
//                                )
//                        ),
//                        new FileManifest(
//                                "data2.bin",
//                                555,
//                                List.of(
//                                        new ChunkManifest(
//                                                1,
//                                                10,
//                                                "2.5 GB",
//                                                "CM_3"
//                                        ),
//                                        new ChunkManifest(
//                                                10,
//                                                20,
//                                                "2.5 GB",
//                                                "CM_4"
//                                        )
//                                )
//                        ),
//                        new FileManifest(
//                                "install.exe",
//                                555,
//                                List.of(
//                                        new ChunkManifest(
//                                                1,
//                                                10,
//                                                "100 GB",
//                                                "CM_5"
//                                        )
//                                )
//                        )
//                )
//        );
//
//        System.out.println();
//
//
//    }
//}
