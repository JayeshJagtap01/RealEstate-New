package com.magic.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.magic.domain.offers;

public interface offer_Repository extends JpaRepository<offers, Long> {

    List<offers> findByActiveTrue();

    List<offers> findByBankName(String bankName);

}