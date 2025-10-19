package com.grace.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class GraceRepositoryTest {
    @Autowired
    private GraceRepository graceRepository;

    @Test
    public void testCollect_Success() {
        Map<String, Object> collectResult = graceRepository.collect(
            "title testcollect success",
            "https://example.com/test", 
            "Test description", 
            new String[]{"test", "example"}, 
            "testPlayer"
        );

        assertNotNull(collectResult);
        assertTrue(collectResult.containsKey("result"));
        
        String resultStr = (String) collectResult.get("result");
        assertNotNull(resultStr);
    }

    @Test
    public void testShow_Success() {
        Map<String, Object> collectResult = graceRepository.collect(
            "title testshow success",
            "https://example.com/show", 
            "Show test description", 
            new String[]{"show", "test"}, 
            "testPlayer"
        );
        String collectResultStr = (String) collectResult.get("result");
        
        Long graceId = Long.parseLong(collectResultStr.replaceAll("[^0-9]", ""));

        Map<String, Object> showResult = graceRepository.show(
            graceId, 
            "testPlayer"
        );

        assertNotNull(showResult);
        assertTrue(showResult.containsKey("result"));
    }

    @Test
    public void testEnhance_Success() {
        Map<String, Object> collectResult = graceRepository.collect(
            "title testenhance success",
            "https://example.com/enhance", 
            "Enhance test description", 
            new String[]{"enhance", "test"}, 
            "testPlayer"
        );
        String collectResultStr = (String) collectResult.get("result");
        
        Long graceId = Long.parseLong(collectResultStr.replaceAll("[^0-9]", ""));

        Map<String, Object> enhanceResult = graceRepository.enhance(
            graceId,
            "title testenhance succeess",  
            "Updated description", 
            new String[]{"updated", "tag"}, 
            "testPlayer"
        );

        assertNotNull(enhanceResult);
        assertTrue(enhanceResult.containsKey("result"));
    }

    @Test
    public void testRemoveTag_Success() {
        Map<String, Object> collectResult = graceRepository.collect(
            "title testremovetag success",
            "https://example.com/removetag", 
            "Remove tag test description", 
            new String[]{"remove", "tag", "test"}, 
            "testPlayer"
        );
        String collectResultStr = (String) collectResult.get("result");
        
        Long graceId = Long.parseLong(collectResultStr.replaceAll("[^0-9]", ""));

        Map<String, Object> removeTagResult = graceRepository.removeTag(
            graceId, 
            "remove", 
            "testPlayer"
        );

        assertNotNull(removeTagResult);
        assertTrue(removeTagResult.containsKey("result"));
    }

    @Test
    public void testGetAllTags_Success() {
        Map<String, Object> tagsResult = graceRepository.getAllTags("testPlayer");

        assertNotNull(tagsResult);
        assertTrue(tagsResult.containsKey("result"));
    }

    @Test
    public void testFilter_Success() {
        Map<String, Object> filterResult = graceRepository.filter(
            "", // empty search 
            new String[]{"test"}, 
            "testPlayer"
        );

        // Verify the result
        assertNotNull(filterResult);
        assertTrue(filterResult.containsKey("result"));
    }

    @Test
    public void testDelete_Success() {
        Map<String, Object> collectResult = graceRepository.collect(
            "title testdelete success",
            "https://example.com/delete", 
            "Delete test description", 
            new String[]{"delete", "test"}, 
            "testPlayer"
        );
        String collectResultStr = (String) collectResult.get("result");
        
        Long graceId = Long.parseLong(collectResultStr.replaceAll("[^0-9]", ""));

        Map<String, Object> deleteResult = graceRepository.delete(
            graceId, 
            "testPlayer"
        );

        assertNotNull(deleteResult);
        assertTrue(deleteResult.containsKey("result"));
    }
}