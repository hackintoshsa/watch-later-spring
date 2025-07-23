package com.hackintoshsa.watchlaterspring.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "watch-later")
public class WatchLater {

    private Integer movieId; // The ID from the Movie Database API
    @JsonAlias({"title", "name", "original_title", "original_name"})
    private String title;
    private String overview;
    private String poster_path;
    private String backdrop_path;
    @JsonAlias({"release_date", "first_air_date"})
    private String release_date;
    private String media_type;
    private Boolean video;
    private String userId;
    private Date createdAt = new Date();
    private Date updatedAt = new Date();
}
