package com.magic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.magic.domain.offers;
import com.magic.repository.offer_Repository;

@Service
public class offer_Service {

    @Autowired
    private offer_Repository bankOfferRepository;

    // get all offers
    public List<offers> getAllOffers() {
        return bankOfferRepository.findAll();
    }

    // active offers
    public List<offers> getActiveOffers() {
        return bankOfferRepository.findByActiveTrue();
    }

    // save offer
    public offers saveOffer(offers offer) {
        return bankOfferRepository.save(offer);
    }

    // delete offer
    public void deleteOffer(Long id) {
        bankOfferRepository.deleteById(id);
    }

    // get single offer
    public offers getOffer(Long id) {
        return bankOfferRepository.findById(id).orElse(null);
    }

	public List<offers> getOffersForLoan(double loanAmount, String city) {
		return bankOfferRepository.findByActiveTrue();
	}

}