package com.itinerarytravel.util;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUploadUtil {

    private static final String UPLOAD_DIR =
            "uploads/";

    private FileUploadUtil() {
    }

    public static String uploadFile(
            MultipartFile file)
            throws IOException {

        Path path =
                Paths.get(
                        UPLOAD_DIR
                                + file.getOriginalFilename());

        Files.createDirectories(
                path.getParent());

        Files.write(
                path,
                file.getBytes());

        return path.toString();

    }

}