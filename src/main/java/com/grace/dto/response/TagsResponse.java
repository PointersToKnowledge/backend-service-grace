package com.grace.dto.response;

import java.util.List;

public class TagsResponse {
    public List<String> tags; 

    public TagsResponse() {}
    
    public TagsResponse(List<String> tags){
        this.tags = tags; 
    }
}
