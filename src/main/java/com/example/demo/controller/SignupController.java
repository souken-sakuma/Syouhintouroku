package com.example.demo.controller;

import org.springframework.context.MessageSource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.constant.MessageConst;
import com.example.demo.form.SignupForm;
import com.example.demo.service.SignupService;
import com.example.demo.util.AppUtil;

import lombok.RequiredArgsConstructor;

/**
 * ユーザー登録画面コントローラー
*/
@Controller
@RequiredArgsConstructor
public class SignupController {

	/** ユーザー登録画面サービス */
	private final SignupService service;
	/** PasswordEncoder */
	private final PasswordEncoder passwordEncoder;
	/** メッセージソース */
	private final MessageSource messageSource;
	
	
	@GetMapping("/signup")
	public String view(Model model, SignupForm form){
		return "signup";
	}
	
	
	/**
	 * 初期表示
	 * @param model モデル
	 * @param form 入力画面
	 * @return 表示画面
	*/
	
	
	
	
	/**
	 * ユーザー登録
	 * @param model モデル
	 * @param form 入力情報
	 * @return 表示画面
	*/
	@PostMapping("/signup")
	public String signup(Model model, SignupForm form) {

	    var userInfoOpt = service.resistUserInfo(form);

	    if (userInfoOpt.isEmpty()) {
	        // 登録失敗（例：login_id が重複）
	        var errorMsg = AppUtil.getMessage(messageSource, MessageConst.SIGNUP_EXISTED_LOGIN_ID);
	        model.addAttribute("message", errorMsg);
	        return "signup";   // ← エラー時は登録画面に戻す
	    }

	    // 登録成功
	    var successMsg = AppUtil.getMessage(messageSource, MessageConst.SIGNUP_RESIST_SUCCEED);
	    model.addAttribute("message", successMsg);

	    return "redirect:/login";   // ← 成功時はログイン画面へ
	}

}

