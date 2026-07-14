package com.irctc.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.irctc.entity.BookingEntity;

@Repository
public interface BookingRepository extends JpaRepository<BookingEntity, Long>
{
	  BookingEntity findByPnrNumber(String pnrNumber);
	  
	  
	  List<BookingEntity> findByUserName(String userId,Pageable pageable);
}
