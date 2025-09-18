package com.music.musify.repository;

import com.music.musify.document.Album;
import com.music.musify.document.Song;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SongRepository extends MongoRepository<Song,String> {
}
