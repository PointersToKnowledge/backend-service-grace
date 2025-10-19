package com.grace.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.grace.dto.request.CollectGraceDto;
import com.grace.dto.request.EnhanceGraceDto;
import com.grace.dto.response.*;
import com.grace.exception.GraceException;
import com.grace.repository.GraceRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GraceServiceTest {
    private GraceService graceService;

    @Mock
    private GraceRepository graceRepository;

    @Mock
    private RabbitTemplate rabbitTemplate;

    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() throws Exception {
        objectMapper = new ObjectMapper();
        graceService = new GraceService(graceRepository, rabbitTemplate, objectMapper);
    }

    @Test
    public void testCollect_Success() throws Exception {
        // Arrange
        CollectGraceDto dto = new CollectGraceDto();
        dto.title = "title testcollect success";
        dto.link = "https://example.com";
        dto.description = "Test Grace";
        dto.tags = new String[]{"test", "example"};

        IdResponse idResponse = new IdResponse(null); // Use null for the ID
        Map<String, Object> result = new HashMap<>();
        result.put("result", objectMapper.writeValueAsString(idResponse));

        when(graceRepository.collect(
            eq(dto.title),
            eq(dto.link), 
            eq(dto.description), 
            eq(dto.tags), 
            eq("testPlayer")
        )).thenReturn(result);

        // Apply
        IdResponse response = graceService.collect("testPlayer", dto);

        // Assert
        assertNotNull(response);
    }

    @Test
    public void testCollect_Failure() throws Exception {
        // Arrange
        CollectGraceDto dto = new CollectGraceDto();
        dto.link = null;
        dto.description = "Test Grace";
        dto.tags = new String[]{"test", "example"};

        // Apply & Assert
        assertThrows(GraceException.class, () -> {
            graceService.collect("testPlayer", dto);
        });
    }

    @Test
    public void testShow_Success() throws Exception {
        // Arrange
        GraceResponse graceResponse = new GraceResponse(
            null, // Use null for the ID 
            "title testshow success",
            "https://example.com", 
            "Test Grace", 
            new String[]{"test", "example"}, 
            null, 
            null, 
            "testPlayer"
        );
        Map<String, Object> result = new HashMap<>();
        result.put("result", objectMapper.writeValueAsString(graceResponse));

        when(graceRepository.show(eq(1L), eq("testPlayer"))).thenReturn(result);

        // Apply
        GraceResponse response = graceService.show("testPlayer", 1L);

        // Assert
        assertNotNull(response);
        assertEquals("https://example.com", response.link);
    }

    @Test
    public void testShow_Failure() throws Exception {
        assertThrows(GraceException.class, () -> {
            graceService.show("testPlayer", null);
        });
    }

    @Test
    public void testEnhance_Success() throws Exception {
        // Arrange
        EnhanceGraceDto dto = new EnhanceGraceDto();
        dto.title = "title testenhance success";
        dto.description = "Updated description";
        dto.tags = new String[]{"updated", "tag"};

        SuccessResponse successResponse = new SuccessResponse(true, "Grace enhanced");
        Map<String, Object> result = new HashMap<>();
        result.put("result", objectMapper.writeValueAsString(successResponse));

        when(graceRepository.enhance(
            eq(1L), 
            eq(dto.title),
            eq(dto.description), 
            eq(dto.tags), 
            eq("testPlayer")
        )).thenReturn(result);

        // Apply
        SuccessResponse response = graceService.enhance("testPlayer", 1L, dto);

        // Assert
        assertNotNull(response);
        assertTrue(response.success);
    }

    @Test
    public void testEnhance_Failure() throws Exception {
        EnhanceGraceDto dto = new EnhanceGraceDto();
        dto.description = "Updated description";
        dto.tags = new String[]{"updated", "tag"};

        assertThrows(GraceException.class, () -> {
            graceService.enhance(null, 1L, dto);
        });
    }

    @Test
    public void testDelete_Success() throws Exception {
        // Arrange
        SuccessResponse successResponse = new SuccessResponse(true, "Grace deleted");
        Map<String, Object> result = new HashMap<>();
        result.put("result", objectMapper.writeValueAsString(successResponse));

        when(graceRepository.delete(eq(1L), eq("testPlayer"))).thenReturn(result);

        // Apply
        SuccessResponse response = graceService.delete("testPlayer", 1L);

        // Assert
        assertNotNull(response);
        assertTrue(response.success);
    }

    @Test
    public void testDelete_Failure() throws Exception {
        assertThrows(GraceException.class, () -> {
            graceService.delete("testPlayer", null);
        });
    }

    @Test
    public void testRemoveTag_Success() throws Exception {
        // Arrange
        SuccessResponse successResponse = new SuccessResponse(true, "Tag removed");
        Map<String, Object> result = new HashMap<>();
        result.put("result", objectMapper.writeValueAsString(successResponse));

        when(graceRepository.removeTag(eq(1L), eq("test"), eq("testPlayer"))).thenReturn(result);

        // Apply
        SuccessResponse response = graceService.removeTag("testPlayer", 1L, "test");

        // Assert
        assertNotNull(response);
        assertTrue(response.success);
    }

    @Test
    public void testRemoveTag_Failure() throws Exception {
        assertThrows(GraceException.class, () -> {
            graceService.removeTag("testPlayer", null, "test");
        });
    }

    @Test
    public void testGetAllTags_Success() throws Exception {
        // Arrange
        TagsResponse tagsResponse = new TagsResponse(Arrays.asList("test", "example"));
        Map<String, Object> result = new HashMap<>();
        result.put("result", objectMapper.writeValueAsString(tagsResponse));

        when(graceRepository.getAllTags(eq("testPlayer"))).thenReturn(result);

        // Apply
        TagsResponse response = graceService.getAllTags("testPlayer");

        // Assert
        assertNotNull(response);
        assertEquals(2, response.tags.size());
        assertTrue(response.tags.contains("test"));
        assertTrue(response.tags.contains("example"));
    }

    @Test
    public void testGetAllTags_Failure() throws Exception {
        assertThrows(GraceException.class, () -> {
            graceService.getAllTags(null);
        });
    }

    @Test
    public void testFilter_Success() throws Exception {
        // Arrange
        GracesResponse gracesResponse = new GracesResponse();
        GraceResponse grace1 = new GraceResponse(
            null, // Use null for ID 
            "title testfilter success",
            "https://example1.com", 
            "Test Grace 1", 
            new String[]{"test"}, 
            null, 
            null, 
            "testPlayer"
        );
        GraceResponse grace2 = new GraceResponse(
            null, // Use null for ID
            "title testfilter success",
            "https://example2.com", 
            "Test Grace 2", 
            new String[]{"example"}, 
            null,
            null,
            "testPlayer"
        );
        gracesResponse.graces = Arrays.asList(grace1, grace2);
        Map<String, Object> result = new HashMap<>();
        result.put("result", objectMapper.writeValueAsString(gracesResponse));

        when(graceRepository.filter(
            eq("search"), 
            eq(new String[]{"test", "example"}), 
            eq("testPlayer")
        )).thenReturn(result);

        // Apply
        List<GraceResponse> response = graceService.filter("testPlayer", "search", new String[]{"test", "example"});

        // Assert
        assertNotNull(response);
        assertEquals(2, response.size());
        assertEquals("https://example1.com", response.get(0).link);
        assertEquals("https://example2.com", response.get(1).link);
    }

    @Test
    public void testFilter_Failure() throws Exception {
        assertThrows(GraceException.class, () -> {
            graceService.filter(null, null, null);
        });
    }
}