package com.chawla2504.bfhl.service;

import com.chawla2504.bfhl.config.BfhlProperties;
import com.chawla2504.bfhl.dto.BfhlRequest;
import com.chawla2504.bfhl.dto.BfhlResponse;
import com.chawla2504.bfhl.dto.HealthResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BfhlServiceImpl implements BfhlService {

    private final BfhlProperties properties;

    public BfhlServiceImpl(BfhlProperties properties) {
        this.properties = properties;
    }

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        List<String> data = request.getData() == null ? Collections.emptyList() : request.getData();

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long sum = 0;

        for (String item : data) {
            if (item == null || item.isEmpty()) {
                continue;
            }

            if (isInteger(item)) {
                long value = Long.parseLong(item);
                sum += value;
                if (value % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
                continue;
            }

            if (item.length() == 1 && Character.isLetter(item.charAt(0))) {
                alphabets.add(String.valueOf(Character.toUpperCase(item.charAt(0))));
                continue;
            }

            if (item.length() == 1 && !Character.isLetterOrDigit(item.charAt(0))) {
                specialCharacters.add(item);
            }
        }

        return new BfhlResponse(
                true,
                properties.getUserId(),
                properties.getEmail(),
                properties.getRollNumber(),
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                String.valueOf(sum),
                buildConcatString(alphabets));
    }

    @Override
    public HealthResponse getHealth() {
        return new HealthResponse(true, properties.getUserId(), "BFHL API is running");
    }

    private boolean isInteger(String value) {
        if (value.startsWith("-")) {
            return value.length() > 1 && value.substring(1).chars().allMatch(Character::isDigit);
        }
        return value.chars().allMatch(Character::isDigit);
    }

    private String buildConcatString(List<String> alphabets) {
        StringBuilder result = new StringBuilder();
        for (int i = alphabets.size() - 1; i >= 0; i--) {
            char letter = alphabets.get(i).charAt(0);
            int positionFromEnd = alphabets.size() - 1 - i;
            if (positionFromEnd % 2 == 0) {
                result.append(Character.toUpperCase(letter));
            } else {
                result.append(Character.toLowerCase(letter));
            }
        }
        return result.toString();
    }
}
