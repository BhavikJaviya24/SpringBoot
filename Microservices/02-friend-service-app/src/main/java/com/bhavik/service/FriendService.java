package com.bhavik.service;

import java.util.List;

import com.bhavik.entity.Friend;

public interface FriendService {
	public Friend addFriendContact(Friend friend);
	public List<Object[]> readFriendContacts(String phoneNo);
}
