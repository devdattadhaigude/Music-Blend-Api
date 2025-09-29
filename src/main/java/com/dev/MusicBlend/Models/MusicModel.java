package com.dev.MusicBlend.Models;

import jakarta.persistence.*;

@Entity
@Table(name="MusicModel")
public class MusicModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private int MusicId;
    private String MusicName;
    private String Music;
    private String MusicDescription;
    private int NumberOfLikes;
    private int NumberOfComments;
    private int NumberOfLoves;

    public int getMusicId() {
        return MusicId;
    }

    public void setMusicId(int musicId) {
        MusicId = musicId;
    }

    public int getNumberOfLikes() {
        return NumberOfLikes;
    }

    public void setNumberOfLikes(int numberOfLikes) {
        NumberOfLikes = numberOfLikes;
    }

    public int getNumberOfComments() {
        return NumberOfComments;
    }

    public void setNumberOfComments(int numberOfComments) {
        NumberOfComments = numberOfComments;
    }

    public int getNumberOfLoves() {
        return NumberOfLoves;
    }

    public void setNumberOfLoves(int numberOfLoves) {
        NumberOfLoves = numberOfLoves;
    }

    public MusicModel(int MusicId, String MusicName, String Music, String MusicDescription){
        this.MusicId = MusicId;
        this.Music = Music;
        this.MusicDescription = MusicDescription;
        this.MusicName = MusicName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMusicName() {
        return MusicName;
    }

    public void setMusicName(String musicName) {
        MusicName = musicName;
    }

    public String getMusic() {
        return Music;
    }

    public void setMusic(String music) {
        Music = music;
    }

    public String getMusicDescription() {
        return MusicDescription;
    }

    public void setMusicDescription(String musicDescription) {
        MusicDescription = musicDescription;
    }

    public MusicModel(){}
}