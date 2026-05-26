package com.bajaj.bfhl.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "udit_verma_22092005";
    private static final String EMAIL = "uditverma230507@acropolis.in";
    private static final String ROLL_NUMBER = "0827CS231281";

    @Override
    public BfhlResponse processRequest(BfhlRequest request) {
        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long sum = 0;
        
        List<String> data = request.getData();
        if (data == null) {
            data = new ArrayList<>();
        }

        StringBuilder allLetters = new StringBuilder();

        for (String item : data) {
            if (item == null || item.isEmpty()) {
                continue;
            }

            if (item.matches("^-?\\d+$")) {
                try {
                    long num = Long.parseLong(item);
                    if (num % 2 == 0) {
                        evenNumbers.add(item);
                    } else {
                        oddNumbers.add(item);
                    }
                    sum += num;
                } catch (NumberFormatException e) {
                    specialCharacters.add(item);
                }
            } else if (item.matches("^[a-zA-Z]+$")) {
                alphabets.add(item.toUpperCase());
            } else {
                specialCharacters.add(item);
            }

            // Extract all letters for concatString
            for (char c : item.toCharArray()) {
                if (Character.isLetter(c)) {
                    allLetters.append(c);
                }
            }
        }

        String concatString = processConcatString(allLetters.toString());

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(USER_ID)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sum(String.valueOf(sum))
                .concatString(concatString)
                .build();
    }

    private String processConcatString(String letters) {
        StringBuilder reversed = new StringBuilder(letters).reverse();
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
        
        return result.toString();
    }
}
