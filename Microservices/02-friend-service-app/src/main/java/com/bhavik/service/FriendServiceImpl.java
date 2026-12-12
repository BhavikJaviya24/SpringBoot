package com.bhavik.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bhavik.entity.Friend;
import com.bhavik.repository.FriendRepository;

@Service("friendService")
public class FriendServiceImpl implements FriendService {

	@Autowired
	private FriendRepository friendRepository;
	
	@Override
	public Friend addFriendContact(Friend friend) {
		
		return friendRepository.checkFriendContact(friend.getPhoneNo(), friend.getFriendNo())==1 ? null 
				: friendRepository.save(friend);
	}

	@Override
	public List<Object[]> readFriendContacts(String phoneNo) {
		return friendRepository.fetchFriendContacts(phoneNo);
	}
	
	
}
