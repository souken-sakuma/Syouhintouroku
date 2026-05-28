package com.example.demo.controller;

import org.springframework.context.MessageSource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.constant.ErrorMessageConst;
import com.example.demo.form.LoginForm;
import com.example.demo.service.LoginService;
import com.example.demo.util.AppUtil;

import lombok.RequiredArgsConstructor;

/**
 * ログイン画面コントローラー
*/
@Controller
@RequiredArgsConstructor
public class LoginController {

	/** ログイン画面サービス */
	private final LoginService service;
	
	/** PasswordEncoder */
	private final PasswordEncoder passwordEncoder;
	
	
	@GetMapping("/login")
	public String view(
	        @RequestParam(value = "error", required = false) String error,
	        Model model,
	        LoginForm form) {

	    if (error != null) {
	        var errorMsg = AppUtil.getMessage(messageSource, ErrorMessageConst.LOGIN_WRONG_INPUT);
	        model.addAttribute("errorMsg", errorMsg);
	    }

	    return "login";
	}
	
	/** メッセージソース */
	private final MessageSource messageSource;
	
	/**
	 * 初期表示
	 * @param model モデル
	 * @param form 入力画面
	 * @return 表示画面
	*/
	
	
	
	
	/**
	 * ログイン
	 * @param model モデル
	 * @param form 入力情報
	 * @return 表示画面
	*/
	@PostMapping("/login")
	public String login(Model model, LoginForm form) {
		var userInfo = service.searchUserById(form.getLoginId());
		var isCorrectUserAuth = userInfo.isPresent()
	            && passwordEncoder.matches(form.getPassword(), userInfo.get().getPassword());
		if (isCorrectUserAuth ) {
			return "redirect:/menu";
		} else {
			var errorMsg = AppUtil.getMessage(messageSource, ErrorMessageConst.LOGIN_WRONG_INPUT );
			model.addAttribute("errorMsg", errorMsg);
			return "login";
			
			
		}
	
	}

}
