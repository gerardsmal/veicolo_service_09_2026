package com.betacom.ve.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.betacom.ve.models.Veicolo;

public interface IVeicoloRepository extends JpaRepository<Veicolo, Integer>,
											JpaSpecificationExecutor<Veicolo>{
}
