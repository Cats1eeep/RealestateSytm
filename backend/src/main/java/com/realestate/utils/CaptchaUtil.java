package com.realestate.utils;

import jakarta.servlet.http.HttpSession;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Random;
import javax.imageio.ImageIO;

/**
 * 验证码工具类
 */
public class CaptchaUtil {

    private static final String CAPTCHA_PREFIX = "captcha:";
    private static final long EXPIRE_TIME = 5 * 60 * 1000;
    private static final Random random = new Random();
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    /**
     * 生成随机验证码
     */
    public static String generateCode() {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            code.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }
        return code.toString();
    }

    /**
     * 生成Base64图片
     */
    public static String generateBase64Image(String code) {
        int width = 120;
        int height = 40;

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // 背景色
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);

        // 画干扰线
        for (int i = 0; i < 5; i++) {
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            g.drawLine(random.nextInt(width), random.nextInt(height), random.nextInt(width), random.nextInt(height));
        }

        // 画验证码
        g.setFont(new Font("Arial", Font.BOLD, 24));
        for (int i = 0; i < code.length(); i++) {
            g.setColor(new Color(random.nextInt(100), random.nextInt(100), random.nextInt(100)));
            g.drawString(String.valueOf(code.charAt(i)), 20 + i * 25, 28);
        }

        g.dispose();

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        try {
            ImageIO.write(image, "png", outputStream);
        } catch (IOException e) {
            throw new RuntimeException("生成验证码图片失败", e);
        }

        return "data:image/png;base64," + Base64.getEncoder().encodeToString(outputStream.toByteArray());
    }

    public static void store(HttpSession session, String key, String code) {
        session.setAttribute(CAPTCHA_PREFIX + key, code);
        session.setAttribute(CAPTCHA_PREFIX + key + ":time", System.currentTimeMillis());
    }

    public static boolean validate(HttpSession session, String key, String code) {
        if (key == null || code == null) {
            return false;
        }

        String storedCode = (String) session.getAttribute(CAPTCHA_PREFIX + key);
        Long storeTime = (Long) session.getAttribute(CAPTCHA_PREFIX + key + ":time");

        if (storedCode == null || storeTime == null) {
            return false;
        }

        if (System.currentTimeMillis() - storeTime > EXPIRE_TIME) {
            remove(session, key);
            return false;
        }

        return storedCode.equalsIgnoreCase(code);
    }

    public static void remove(HttpSession session, String key) {
        session.removeAttribute(CAPTCHA_PREFIX + key);
        session.removeAttribute(CAPTCHA_PREFIX + key + ":time");
    }
}
