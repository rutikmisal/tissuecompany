package com.tissue.tissuecompany.controller;

import com.tissue.tissuecompany.entity.DealerInquiry;
import com.tissue.tissuecompany.repository.DealerInquiryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inquiry")
public class DealerInquiryController {

    @Autowired
    private DealerInquiryRepository inquiryRepository;

    @PostMapping("/submit")
    public DealerInquiry submitInquiry(@RequestBody DealerInquiry inquiry) {
        return inquiryRepository.save(inquiry);
    }

    @GetMapping("/all")
    public List<DealerInquiry> getAllInquiries() {
        return inquiryRepository.findAll();
    }
}
