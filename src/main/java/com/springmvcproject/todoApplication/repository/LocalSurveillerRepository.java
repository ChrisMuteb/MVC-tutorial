package com.springmvcproject.todoApplication.repository;

import com.springmvcproject.todoApplication.entity.LocalSurveiller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocalSurveillerRepository extends JpaRepository<LocalSurveiller, Long> {

}
