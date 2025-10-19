package com.grace.repository;

import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.grace.entity.Grace;

@Repository
public interface GraceRepository extends JpaRepository<Grace, Long> {
    @Query(value = "SELECT graces_collect(:title, :link, :description, :tags, :player) as result", nativeQuery = true)
    Map<String, Object> collect(
        @Param("title")         String title, 
        @Param("link")          String link,
        @Param("description")   String description,
        @Param("tags")          String[] tags,
        @Param("player")        String player
    );

    @Query(value = "SELECT graces_enhance(:id, :title, :description, :tags, :player) as result", nativeQuery = true)
    Map<String, Object> enhance(
        @Param("id")            Long id,
        @Param("title")         String title, 
        @Param("description")   String description,
        @Param("tags")          String[] tags,
        @Param("player")        String player
    );

    @Query(value = "SELECT graces_show(:id, :player) as result", nativeQuery = true)
    Map<String, Object> show(
        @Param("id")        Long id, 
        @Param("player")    String player
    );

    @Query(value = "SELECT graces_delete(:id, :player) as result", nativeQuery = true)
    Map<String, Object> delete(
        @Param("id")        Long id, 
        @Param("player")    String player  
    );

    @Query(value = "SELECT graces_remove_tag(:id, :tag, :player) as result", nativeQuery = true)
    Map<String, Object> removeTag(
        @Param("id")        Long id,
        @Param("tag")       String tag,
        @Param("player")    String player        
    );

    @Query(value = "SELECT graces_get_all_tags(:player) as result", nativeQuery = true)
    Map<String, Object> getAllTags(
        @Param("player") String player
    );
    
    @Query(value = "SELECT graces_filter(:search, :tags, :player) as result", nativeQuery = true)
    Map<String, Object> filter(
        @Param("search")    String search,
        @Param("tags")      String[] tags,
        @Param("player")    String player
    );
}