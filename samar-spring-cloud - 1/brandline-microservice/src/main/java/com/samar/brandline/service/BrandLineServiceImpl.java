package com.samar.brandline.service;


import com.samar.brandline.dto.BrandLineDto;
import com.samar.brandline.entities.BrandLine;
import com.samar.brandline.repos.BrandLineRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class BrandLineServiceImpl implements BrandLineService {

    private BrandLineRepository brandLineRepository;

    @Override
    public BrandLineDto getBrandLineById(Long idBrand) {
        BrandLine bl = brandLineRepository.findById(idBrand).get(); // récupère directement
        return new BrandLineDto(
                bl.getIdLigneMarque(),
                bl.getDateLancement(),
                bl.getDescription(),
                bl.getNomLigne(),
                bl.getPublicCible()
        );
    }
}
