package com.davilugon_code.qrcode.generator.infraestructure;

import com.davilugon_code.qrcode.generator.ports.StoragePort;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Primary
public class FakeStorageAdapter implements StoragePort {

    @Override
    public String uploadFile(byte[] file, String fileName, String contentType) {
        // Simula um upload
        return "http://localhost:8080/fake-storage/" + fileName + ".png";
    }
}
