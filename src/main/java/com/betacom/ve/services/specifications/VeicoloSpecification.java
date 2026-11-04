package com.betacom.ve.services.specifications;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.betacom.ve.dto.input.VeicoloFilterReq;
import com.betacom.ve.models.Veicolo;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class VeicoloSpecification {
	/*
	 * cb.equal(a, b)	a = b
     * cb.and(p1, p2)	p1 AND p2
     * cb.or(p1, p2)	p1 OR p2
     * cb.not(p1)	NOT p1
     * cb.like(a, pattern)	a LIKE pattern
	 */
    public static Specification<Veicolo> search(VeicoloFilterReq filter) {
    	log.debug("search (specification) {}", filter);
    	
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (filter.getId() != null) {
                predicates.add(cb.equal(root.get("id"), filter.getId()));
            }

            if (filter.getTipo() != null) {
                predicates.add(cb.equal(
                			root.join("tipoVeicolo").get("id"),filter.getTipo()));
            }

            if (filter.getCategoria() != null) {
                predicates.add(cb.equal(
                        root.join("categorie").get("id"),filter.getCategoria())
                );
            }

            if (filter.getAlimentazione() != null) {
                predicates.add(cb.equal(
                        root.join("tipoAlimentazione").get("id"),filter.getAlimentazione())
                );
            }

            if (filter.getColore() != null) {
                predicates.add(cb.equal(
                        root.join("colore").get("id"),filter.getColore())
                );
            }

            if (filter.getMarca() != null) {
                predicates.add(cb.equal(
                        root.join("marca").get("id"),filter.getMarca())
                );
            }

            if (filter.getPorte() != null) {
                predicates.add(cb.equal(
                        root.join("macchina", JoinType.LEFT).get("numeroPorte"),filter.getPorte())
                );
            }
            if (filter.getTarga() != null && !filter.getTarga().isBlank()) {
                Join<Veicolo, ?> macchina =
                    root.join("macchina", JoinType.LEFT);

                Join<Veicolo, ?> moto =
                    root.join("moto", JoinType.LEFT);

                predicates.add(cb.or(                        
                		cb.equal(macchina.get("targa"),filter.getTarga()),
                        cb.equal(moto.get("targa"),filter.getTarga()))
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
