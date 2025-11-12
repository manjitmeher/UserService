package com.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.user.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

//	@Query("select a from address a where a.user_id = :userId")
//	ArrayList<Address> getAddressListByUserId(@Param("userId") String userId);
}
