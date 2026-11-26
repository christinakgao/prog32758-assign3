package com.enterprise.java.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.enterprise.java.data.MyUserDetailsRepository;
import com.enterprise.java.models.MyUserDetails;

@Service
public class MyUserDetailsService implements UserDetailsService {
	
	@Autowired
	private MyUserDetailsRepository myUserDetailsRepository;
		
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
				
			MyUserDetails mud = myUserDetailsRepository.findByUsername(username);
				
			if (mud == null) throw new UsernameNotFoundException("User not found.");
				
			return mud;
	}

}
