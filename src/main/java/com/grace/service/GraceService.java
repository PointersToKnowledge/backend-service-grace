package com.grace.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.grace.dto.request.CollectGraceDto;
import com.grace.dto.request.EnhanceGraceDto;

import com.grace.dto.response.GraceResponse;
import com.grace.dto.response.GracesResponse;
import com.grace.dto.response.IdResponse;
import com.grace.dto.response.SuccessResponse; 
import com.grace.dto.response.TagsResponse;
import com.grace.exception.GraceException;
import com.grace.repository.GraceRepository;

@Service
@Transactional
@SuppressWarnings("ThrowableResultIgnored")
public class GraceService {
    public final GraceRepository graceRepository;
    public final RabbitTemplate rabbitTemplate;
    public final ObjectMapper objectMapper;
    private static final Logger logger = LoggerFactory.getLogger(GraceService.class);

    public GraceService(
        GraceRepository graceRepository,
        RabbitTemplate rabbitTemplate,
        ObjectMapper objectMapper
    ) {
        this.graceRepository = graceRepository;
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @SuppressWarnings("UseSpecificCatch")
    public IdResponse collect(String player, CollectGraceDto dto) {
        try {
            Map<String, Object> result = graceRepository.collect(
                dto.title, 
                dto.link,
                dto.description,
                dto.tags,
                player
            );

            String jsonString = (String) result.get("result");
            IdResponse response = objectMapper.readValue(jsonString, IdResponse.class);

            // RabbitMQ event
            Map<String, Object> eventData = new HashMap<>();
            eventData.put("id", response.id);
            eventData.put("link", dto.link);
            eventData.put("player", dto.player);
            rabbitTemplate.convertAndSend("grace-events", "grace.created", eventData);

            return response;
        } catch (Exception e) {
            logger.error("Failed to collect grace", e);
            throw new GraceException("Failed to collect grace", e);
        }
    }

    @SuppressWarnings("UseSpecificCatch")
    public GraceResponse show(String player, Long id) {
        try {
            Map<String, Object> result = graceRepository.show(
                id, 
                player
            );
            
            String jsonString = (String) result.get("result");
            return objectMapper.readValue(jsonString, GraceResponse.class);
        } catch (Exception e) {
            logger.error("Failed to show grace with id: {}", id, e);
            throw new GraceException("Failed to show grace", e);
        }
    }

    public SuccessResponse enhance(String player, Long id, EnhanceGraceDto dto) {
        try {
            logger.debug("Enhancing grace with id: {}", id);
            Map<String, Object> result = graceRepository.enhance(
                id, 
                dto.title, 
                dto.description, 
                dto.tags, 
                player
            );

            String jsonString = (String) result.get("result");
            return objectMapper.readValue(jsonString, SuccessResponse.class);
        } catch (Exception e) {
            logger.error("Failed to enhance grace with id: {}", id, e);
            throw new GraceException("Failed to enhance grace", e);
        }
    }

    @SuppressWarnings("UseSpecificCatch")
    public SuccessResponse delete(String player, Long id) {
        try {
            Map<String, Object> result = graceRepository.delete(
                id, 
                player
            );

            String jsonString = (String) result.get("result");
            
            // RabbitMQ event
            Map<String, Object> eventData = new HashMap<>();
            eventData.put("id", id);
            eventData.put("player", player);
            rabbitTemplate.convertAndSend("grace-events", "grace.deleted", eventData);

            return objectMapper.readValue(jsonString, SuccessResponse.class);
        } catch (Exception e) {
            logger.error("Failed to delete grace", e);
            throw new GraceException("Failed to delete grace", e);
        }
    }

    public SuccessResponse removeTag(String player, Long id, String tag) {
        try {
            Map<String, Object> result = graceRepository.removeTag(
                id, 
                tag,    // in the name of restfulapi
                player  // with all due respect, what the fuck
            );

            String jsonString = (String) result.get("result");
            return objectMapper.readValue(jsonString, SuccessResponse.class);
        } catch (Exception e) {
            logger.error("Failed to remove tag from grace", e);
            throw new GraceException("Failed to remove tag from grace", e);
        }
    }

    @SuppressWarnings("UseSpecificCatch")
    public TagsResponse getAllTags(String player) {
        try {
            Map<String, Object> result = graceRepository.getAllTags(player);
            
            // Parse the JSON result
            String jsonString = (String) result.get("result");
            return objectMapper.readValue(jsonString, TagsResponse.class);
        } catch (Exception e) {
            logger.error("Failed to fetch all tags", e);
            throw new GraceException("Failed to fetch all tags", e);
        }
    }

    @SuppressWarnings("UseSpecificCatch")
    public List<GraceResponse> filter(String player, String search, String[] tags) {
        try {
            Map<String, Object> result = graceRepository.filter(
                search, 
                tags, 
                player
            );
            
            // Parse the JSON result
            String jsonString = (String) result.get("result");
            GracesResponse response = objectMapper.readValue(jsonString, GracesResponse.class);
            return response.graces;
        } catch (Exception e) {
            logger.error("Failed to filter graces", e);
            throw new GraceException("Failed to filter graces", e);
        }
    }
}