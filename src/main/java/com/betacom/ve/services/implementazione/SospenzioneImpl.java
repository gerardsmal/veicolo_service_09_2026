package com.betacom.ve.services.implementazione;

import com.betacom.ve.models.Sospenzione;
import java.util.List;

import org.springframework.stereotype.Service;

import com.betacom.ve.dto.input.KeyIntegerReq;
import com.betacom.ve.dto.output.KeyIntegerDTO;
import com.betacom.ve.exceptions.AcademyException;
import com.betacom.ve.mappers.KeyIntegerMapper;
import com.betacom.ve.models.Colore;
import com.betacom.ve.repositories.IColoreRepository;
import com.betacom.ve.repositories.ISospenzioneRepository;
import com.betacom.ve.services.interfaces.IColoreServices;
import com.betacom.ve.services.interfaces.ISospenzioneServices;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class SospenzioneImpl implements ISospenzioneServices{
	private final Sospenzione sospenzione;
	private final ISospenzioneRepository sosR;
	
	@Transactional
	@Override
	public void create(KeyIntegerReq req) throws Exception {
		log.debug("create {}", req);
		Sospenzione col = new Sospenzione();
		col.setNome(req.getValue());
		
		sosR.save(col);
		
	}
	
	@Transactional
	@Override
	public void delete(Integer id) throws Exception {
		log.debug("delete {}", id);
		Sospenzione sos = sosR.findById(id)
				.orElseThrow(() -> new AcademyException("key_ntfnd"));
		if (!sos.getBici().isEmpty())
			new AcademyException("key_inuse");
		sosR.delete(sos);
	}

	@Override
	public List<KeyIntegerDTO> list() {
		log.debug("List");
		List<Sospenzione> lS = sosR.findAll();
		
		return KeyIntegerMapper.keyIntegerToDTO(lS);
	}

}
