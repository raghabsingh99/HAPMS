package com.health.appointment.system.HAPMS.service;


import com.health.appointment.system.HAPMS.Repository.LabReportRepository;
import com.health.appointment.system.HAPMS.entity.LabReport;
import com.health.appointment.system.HAPMS.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.apache.el.lang.ELArithmetic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LabReportService {
    private final LabReportRepository labReportRepository;

    @Value("${app.files.labReportsDir}")
    private String dir;

    public LabReport upload(Long patientId, Long appointmentId, MultipartFile file) throws IOException {
        Files.createDirectories(Paths.get(dir) );

        String stored = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path target = Paths.get(dir, stored);
        if (!Files.exists(target)) {
            throw new FileNotFoundException("File not found: " + target);
        }

        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

        LabReport labReport = LabReport.builder()
                .patientId(patientId)
                .appointmentId(appointmentId)
                .originalFileName(file.getOriginalFilename())
                .storedFileName(file.getContentType())
                .contentType(file.getContentType())
                .size(file.getSize())
                .build();
        return labReportRepository.save(labReport);

    }

    public LabReport getMeta(Long id){
        return labReportRepository.findById(id).orElseThrow(()->
                new NotFoundException("LabReport not found"+id));
    }

    public Path getFilePath(Long id){
        LabReport labReport = getMeta(id);
        return Paths.get(dir).resolve(labReport.getStoredFileName());
    }


}
