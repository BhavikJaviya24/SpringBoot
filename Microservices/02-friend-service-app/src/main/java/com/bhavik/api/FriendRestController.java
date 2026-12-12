package com.bhavik.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bhavik.entity.Friend;
import com.bhavik.service.FriendService;

@RestController
public class FriendRestController {

	@Autowired
	private FriendService friendService;
	
	@PostMapping("/friend/save")
	public ResponseEntity<Friend> addFriend(@RequestBody Friend friend){
		Friend updated = friendService.addFriendContact(friend);
		return updated==null ? new ResponseEntity<>(HttpStatus.CONFLICT) 
				: new ResponseEntity<>(updated, HttpStatus.OK);
	}
	
	@GetMapping("/friend/{phoneNo}")
	public ResponseEntity<List<Object[]>> getFriendList(@PathVariable String phoneNo){
		List<Object[]> list = friendService.readFriendContacts(phoneNo);
		return list.isEmpty() ? new ResponseEntity<>( HttpStatus.NOT_FOUND)
				: new ResponseEntity<>(friendService.readFriendContacts(phoneNo), HttpStatus.OK);
	}
}
