package com.springmvcproject.todoApplication.service;

import com.springmvcproject.todoApplication.entity.LocalSurveiller;
import com.springmvcproject.todoApplication.repository.LocalSurveillerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LocalSurveillerService {
    private final LocalSurveillerRepository localSurveillerRepository;

    public LocalSurveillerService(LocalSurveillerRepository localSurveillerRepository) {
        this.localSurveillerRepository = localSurveillerRepository;
    }

    public List<LocalSurveiller> getAllLocalSurveiller(){
        return localSurveillerRepository.findAll();
    }
    public Optional<LocalSurveiller> findLocalSurveillerById(Long id){
        return localSurveillerRepository.findById(id);
    }
    public LocalSurveiller saveLocalSurveiller(LocalSurveiller localSurveiller){
        return localSurveillerRepository.save(localSurveiller);
    }
}
