package com.hargun.bfhl.service.impl;

import com.hargun.bfhl.dto.BfhlRequest;
import com.hargun.bfhl.dto.BfhlResponse;
import com.hargun.bfhl.service.BfhlService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Value("${bfhl.user.firstname:hargun}")
    private String firstname;

    @Value("${bfhl.user.lastname:singh}")
    private String lastname;

    @Value("${bfhl.user.dob:24062026}")
    private String dob;

    @Value("${bfhl.user.email:your_email@example.com}")
    private String email;

    @Value("${bfhl.user.roll-number:YOUR_ROLL_NUMBER}")
    private String rollNumber;

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        if (request == null || request.getData() == null) {
            throw new IllegalArgumentException("Request or request data cannot be null");
        }

        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> special = new ArrayList<>();

        long sum = 0;
        StringBuilder alphaConcat = new StringBuilder();

        for (String item : request.getData()) {
            if (item == null) {
                continue;
            }
            String trimmed = item.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            if (trimmed.matches("\\d+")) {
                int num = Integer.parseInt(trimmed);
                if (num % 2 == 0) {
                    even.add(trimmed);
                } else {
                    odd.add(trimmed);
                }
                sum += num;
            } 
            else if (trimmed.matches("[a-zA-Z]+")) {
                alphabets.add(trimmed.toUpperCase());
                alphaConcat.append(trimmed);
            } 
            else {
                special.add(trimmed);
            }
        }

        String concat = buildAlternateCaps(alphaConcat.reverse().toString());

        String userId = String.format("%s_%s_%s", 
                firstname.toLowerCase().replaceAll("\\s+", "_"), 
                lastname.toLowerCase().replaceAll("\\s+", "_"), 
                dob);

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(userId)
                .email(email)
                .rollNumber(rollNumber)
                .oddNumbers(odd)
                .evenNumbers(even)
                .alphabets(alphabets)
                .specialCharacters(special)
                .sum(String.valueOf(sum))
                .concatString(concat)
                .build();
    }

    private String buildAlternateCaps(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(Character.toLowerCase(str.charAt(i)));
            }
        }
        return sb.toString();
    }
}
