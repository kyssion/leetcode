package com.test;

import org.apache.commons.lang3.StringUtils;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.*;
public class Main {
    private static final Charset UTF_8 = StandardCharsets.UTF_8;
    public static String getSignStr(Map<String, Object> params) {
        List<String> paramStr = new ArrayList<>(params.size());
        for (String key : params.keySet()) {
            paramStr.add(key + "=" + params.get(key));
        }
        Collections.sort(paramStr);
        return StringUtils.join(paramStr, "&");
    }
    public static String generateSign(String content, String algorithm, String securityKey){
    content += securityKey;
            System.out.println("sign_str: " + content);
    MessageDigest md;
    try {
        md = MessageDigest.getInstance(algorithm);
    } catch (NoSuchAlgorithmException e) {
        throw new IllegalArgumentException(e);
    }
  		return bytesToHex(md.digest(content.getBytes(UTF_8)));
}
    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        HashMap<String, Object> params = new HashMap<>(10);
        String signType = "MD5";
        String securityKey = ""; // 账号的securityKey
        SimpleDateFormat sdf = new SimpleDateFormat();
        long timestamp = System.currentTimeMillis()/1000;
        params.put("user_id", 132520);
        params.put("role_id", 132520);
        params.put("version", "2.0");
        params.put("sign_type", signType);
        params.put("timestamp", timestamp);
        String signStr = Main.getSignStr(params);
        System.out.println("params_str: " + signStr);
        String sign = Main.generateSign(signStr, signType, securityKey);
        System.out.println("sign: " + sign);
        params.put("sign", sign);
    }
}