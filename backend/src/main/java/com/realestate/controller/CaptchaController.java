package com.realestate.controller;

import com.realestate.utils.CaptchaUtil;
import com.realestate.vo.CaptchaVO;
import com.realestate.vo.ResultVO;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/captcha")
public class CaptchaController {

    @GetMapping
    public ResultVO<CaptchaVO> generateCaptcha(HttpSession session) {
        String captchaKey = UUID.randomUUID().toString();
        String captchaCode = CaptchaUtil.generateCode();
        String base64Image = CaptchaUtil.generateBase64Image(captchaCode);

        CaptchaUtil.store(session, captchaKey, captchaCode);

        CaptchaVO captchaVO = new CaptchaVO();
        captchaVO.setCaptchaKey(captchaKey);
        captchaVO.setCaptchaImage(base64Image);

        return ResultVO.success(captchaVO);
    }
}
