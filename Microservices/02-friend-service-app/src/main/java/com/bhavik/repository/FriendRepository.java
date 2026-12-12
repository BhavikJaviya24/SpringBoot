package com.bhavik.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bhavik.entity.Friend;

public interface FriendRepository extends JpaRepository<Friend, Integer> {
	
	@Query("select count(f) from Friend f where f.phoneNo = :phoneNo and f.friendNo = :friendNo")
	public int checkFriendContact(@Param("phoneNo") String phoneNo, @Param("friendNo") String friendNo);
	
	@Query("select f.friendNo, f.friendName from Friend f where f.phoneNo = :phoneNo")
	public List<Object[]> fetchFriendContacts(@Param("phoneNo") String phoneNo);
}
