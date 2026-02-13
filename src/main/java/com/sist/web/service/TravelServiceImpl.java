package com.sist.web.service;
import java.util.*;

import org.springframework.stereotype.Service;

import com.sist.web.dto.*;
import com.sist.web.entity.*;
import com.sist.web.repository.BusanTravelRepository;
import com.sist.web.repository.JejuTravelRepository;
import com.sist.web.repository.SeoulTravelRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TravelServiceImpl implements TravelService {
	private final SeoulTravelRepository seoulRepo;
	private final BusanTravelRepository busanRepo;
	private final JejuTravelRepository jejuRepo;

	@Override
	public CommonsDTO seoulMainData() {
		// TODO Auto-generated method stub
		return seoulRepo.seoulMainData();
	}

	@Override
	public List<CommonsDTO> seoulListData4() {
		// TODO Auto-generated method stub
		return seoulRepo.seoulListData4();
	}

	@Override
	public List<CommonsDTO> jejuListData5() {
		// TODO Auto-generated method stub
		return jejuRepo.jejuListData5();
	}

	@Override
	public List<CommonsDTO> busanListData4() {
		// TODO Auto-generated method stub
		return busanRepo.busanListData4();
	}

	@Override
	public List<AttractionDTO> jejuAttractionData(int start) {
		// TODO Auto-generated method stub
		return jejuRepo.jejuAttractionData(start);
	}

	@Override
	public int jejuTotalPage(int contenttype) {
		// TODO Auto-generated method stub
		return jejuRepo.jejuTotalPage(contenttype);
	}
	
	 @Override
	   public AttractionDTO jejuAttractionDetail(int contentid) {
		// TODO Auto-generated method stub
		return jejuRepo.jejuAttractionDetail(contentid);
	   }
}
