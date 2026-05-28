package com.example.demo.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserInfo;
import com.example.demo.form.SignupForm;
import com.example.demo.repository.UserInfoRepository;

import lombok.RequiredArgsConstructor;




/**
 * ユーザー登録画面 Service
*/
@Service
@RequiredArgsConstructor
public class SignupService {
	private final UserInfoRepository repository;
	private final PasswordEncoder passwordEncoder;
	
	
	/**
	 * ユーザー情報テーブル 新規登録
	 * @param form 入力情報
	 * @return 登録情報(ユーザー情報Entity)、既に同じユーザーIDで登録がある場合はEmpty
	*/	
	public Optional<UserInfo> resistUserInfo(SignupForm form){
		var userInfoExisted = repository.findById(form.getLoginId());
		if (userInfoExisted.isPresent()) {
			return Optional.empty();
		}
		
		var userInfo = new UserInfo();
		userInfo.setLoginId(form.getLoginId());
		userInfo.setPassword(form.getPassword());
		
		var encodedPassword = passwordEncoder.encode(form.getPassword());
		userInfo.setPassword(encodedPassword);
		
		return Optional.of(repository.save(userInfo));
	}
}

