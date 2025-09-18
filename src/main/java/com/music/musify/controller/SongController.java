package com.music.musify.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.music.musify.dto.SongListResponse;
import com.music.musify.dto.SongRequest;
import com.music.musify.service.AlbumService;
import com.music.musify.service.SongService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/songs")
public class SongController {

    private final SongService songService;

    public SongController(SongService songService) {
        this.songService = songService;
    }


    @PostMapping
    public ResponseEntity<?> addSong(@RequestPart("request") String requestString,
                                     @RequestPart("audio")MultipartFile audioFile,
                                     @RequestPart("image")MultipartFile imageFile){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            SongRequest songRequest = objectMapper.readValue(requestString, SongRequest.class);
            songRequest.setImageFile(imageFile);
            songRequest.setAudioFile(audioFile);
            songService.addSong(songRequest);
            return  ResponseEntity.status(HttpStatus.CREATED).body(songService.addSong(songRequest));
        }catch (Exception e){
            return  ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @GetMapping
    public ResponseEntity<?> listSongs() {
        try{
            return ResponseEntity.ok(songService.getAllSongs());
        }catch (Exception e){
            return ResponseEntity.ok(new SongListResponse(false,null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> removeSong(@PathVariable String id){
        try{
               Boolean removed = songService.removeSong(id);
               if(removed){
                   return  ResponseEntity.noContent().build();
               }else{
                   return  ResponseEntity.badRequest().build();
               }
        }catch (Exception e){
            return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }


}
