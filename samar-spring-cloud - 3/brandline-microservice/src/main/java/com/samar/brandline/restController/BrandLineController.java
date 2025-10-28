package com.samar.brandline.restController;


import com.samar.brandline.dto.BrandLineDto;
import com.samar.brandline.service.BrandLineService;
import lombok.AllArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/brandlines")
@AllArgsConstructor
public class BrandLineController {

    private BrandLineService brandLineService;

    @GetMapping("{nom}")
    public ResponseEntity<BrandLineDto> getBrandLineByNom(@PathVariable("nom") String nom) {
        return new ResponseEntity<>(brandLineService.getBrandLineByNom(nom), HttpStatus.OK);
    }
}
