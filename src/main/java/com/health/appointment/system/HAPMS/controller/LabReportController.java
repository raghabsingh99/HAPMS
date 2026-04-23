package com.health.appointment.system.HAPMS.controller;

import com.health.appointment.system.HAPMS.Repository.LabReportRepository;
import com.health.appointment.system.HAPMS.dto.response.PatientResponse;
import com.health.appointment.system.HAPMS.entity.LabReport;
import com.health.appointment.system.HAPMS.service.LabReportService;
import com.health.appointment.system.HAPMS.service.PatientService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/lab-reports")
@RequiredArgsConstructor
public class LabReportController {

    private final LabReportService labReportService;
    private final LabReportRepository labReportRepository;
    private final PatientService patientService;


    @PostMapping("/upload")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public LabReport upload(@RequestParam Long patientId,
                            @RequestParam(required = false) Long appointmentId,
                            @RequestParam("file")MultipartFile file



                            ) throws IOException {
        return  labReportService.upload(patientId,appointmentId,file);

    }

    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public List<LabReport> list(@PathVariable Long patientId){
        return labReportRepository.findByPatientId(patientId);
    }

    @GetMapping("/{id}/download")
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR')")
    public ResponseEntity<FileSystemResource> download( @PathVariable Long id){
        Path path = labReportService.getFilePath(id);
        LabReport meta = labReportService.getMeta(id);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(meta.getContentType()))
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment;filename=\""+meta.getOriginalFileName())
                .body(new FileSystemResource(path));

    }

    @GetMapping("/export/patient.csv")
    @PreAuthorize("hasRole('ADMIN')")
    public void exportPatientCsv(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition","attachment; filename=patient.csv");
        try(PrintWriter writer = response.getWriter()){
            writer.println("id,name,age,email,phone");

            for(PatientResponse p : patientService.getAllPatient()){
                writer.printf("%d,%s,%d,%s,%s%n",
                        p.getId(), safe(p.getName()), p.getAge(), safe(p.getEmail()), safe(p.getPhone()));
            }

        }
    }

    private String safe(String s){
        if(s==null) return "";
        return s.replace(" "," ");
    }
}
