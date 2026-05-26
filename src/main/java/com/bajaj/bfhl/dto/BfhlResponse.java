package com.bajaj.bfhl.dto;

import java.util.List;
import lombok.Builder;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@Builder
public class BfhlResponse {
    
    @JsonProperty("is_success")
    private boolean isSuccess;
    
    @JsonProperty("user_id")
    private String userId;
    
    private String email;
    
    @JsonProperty("roll_number")
    private String rollNumber;
    
    @JsonProperty("odd_numbers")
    private List<String> oddNumbers;
    
    @JsonProperty("even_numbers")
    private List<String> evenNumbers;
    
    private List<String> alphabets;
    
    @JsonProperty("special_characters")
    private List<String> specialCharacters;
    
    private String sum;
    
    @JsonProperty("concat_string")
    private String concatString;
}
