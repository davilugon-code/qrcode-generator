package com.davilugon_code.qrcode.generator.controler;

import com.davilugon_code.qrcode.generator.services.QrCodeGeneratorService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/qrcode")
public class QrCodeControler {

    private final QrCodeGeneratorService service;

    public QrCodeControler(QrCodeGeneratorService service) {
        this.service = service;
    }

    @PostMapping(produces = MediaType.IMAGE_PNG_VALUE)
    public byte[] generate(@RequestBody String text) throws Exception {
        return service.generateQrCode(text);
    }
}
