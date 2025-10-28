package com.samar.makeup.service;

import com.samar.makeup.dto.MakeupDto;
import com.samar.makeup.entities.Makeup;
import com.samar.makeup.repos.MakeupRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class MakeupServiceImpl implements MakeupService {

    private MakeupRepository makeupRepository;

    @Override
    public MakeupDto getMakeupById(Long idMakeup) {
        Makeup makeup = makeupRepository.findById(idMakeup)
                .orElseThrow(() -> new RuntimeException("Makeup not found with id: " + idMakeup));

        return new MakeupDto(
                makeup.getIdMakeup(),
                makeup.getMarque(),
                makeup.getNom(),
                makeup.getPrix(),
                makeup.getType()
        );
    }
}
