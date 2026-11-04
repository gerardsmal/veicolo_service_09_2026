package com.betacom.ve.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.betacom.ve.models.Veicolo;
@Repository
public interface IVeicoloRepository extends JpaRepository<Veicolo, Integer>,
											JpaSpecificationExecutor<Veicolo>{
}
