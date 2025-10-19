package com.grace.controller;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriUtils;

import com.grace.dto.request.CollectGraceDto;
import com.grace.dto.request.EnhanceGraceDto;
import com.grace.dto.response.GraceResponse;
import com.grace.dto.response.IdResponse;
import com.grace.dto.response.TagsResponse;
import com.grace.dto.response.SuccessResponse; 

import com.grace.util.AuthUtil; 
import com.grace.util.JwtUtil; 
import com.grace.service.GraceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/graces")
public class GraceController {
    private final GraceService graceService;
    private final JwtUtil jwtUtil; 

    public GraceController(GraceService graceService, JwtUtil jwtUtil) {
        this.graceService = graceService;
        this.jwtUtil = jwtUtil; 
    }

    @PostMapping
    public ResponseEntity<IdResponse> collect(
        @RequestHeader("Authorization") String authHeader,
        @Valid @RequestBody CollectGraceDto dto
    ) { 
        String player = AuthUtil.extractPlayerFromHeader(jwtUtil, authHeader);
        IdResponse response = graceService.collect(player, dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GraceResponse> show(
        @RequestHeader("Authorization") String authHeader, 
        @PathVariable("id") Long id
    ) {
        String player = AuthUtil.extractPlayerFromHeader(jwtUtil, authHeader);
        GraceResponse grace = graceService.show(player, id);
        return ResponseEntity.ok(grace);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SuccessResponse> enhance(
        @RequestHeader("Authorization") String authHeader, 
        @PathVariable("id") Long id,
        @Valid @RequestBody EnhanceGraceDto dto
    ) {
        String player = AuthUtil.extractPlayerFromHeader(jwtUtil, authHeader);
        SuccessResponse response = graceService.enhance(player, id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SuccessResponse> delete(
        @RequestHeader("Authorization") String authHeader,
        @PathVariable("id") Long id
    ) {
        String player = AuthUtil.extractPlayerFromHeader(jwtUtil, authHeader);
        SuccessResponse response = graceService.delete(player, id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}/tags/{tag}")
    public ResponseEntity<SuccessResponse> removeTag(
        @RequestHeader("Authorization") String authHeader,
        @PathVariable("id") Long id, 
        @PathVariable("tag") String tag
    ) {
        String player = AuthUtil.extractPlayerFromHeader(jwtUtil, authHeader);
        String safeTag = UriUtils.decode(tag, StandardCharsets.UTF_8.name());
        SuccessResponse response = graceService.removeTag(player, id, safeTag);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/tags")
    public ResponseEntity<TagsResponse> getAllTags(
        @RequestHeader("Authorization") String authHeader
    ) {
        String player = AuthUtil.extractPlayerFromHeader(jwtUtil, authHeader);
        TagsResponse response = graceService.getAllTags(player);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<GraceResponse>> filter(
        @RequestHeader("Authorization") String authHeader,
        @RequestParam(required = false) String search,
        @RequestParam(required = false) String[] tags
    ) {
        String player = AuthUtil.extractPlayerFromHeader(jwtUtil, authHeader);
        List<GraceResponse> response = graceService.filter(player, search, tags);
        return ResponseEntity.ok(response);
    }
}