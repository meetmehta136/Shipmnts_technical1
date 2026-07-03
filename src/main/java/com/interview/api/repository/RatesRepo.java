package com.interview.api.repository;

import com.interview.api.model.Rates;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RatesRepo extends JpaRepository<Rates,Long> {
}
