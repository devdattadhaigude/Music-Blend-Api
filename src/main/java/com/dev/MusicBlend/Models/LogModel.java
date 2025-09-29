package com.dev.MusicBlend.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class LogModel {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int logId;

    public int getLogId() {
        return logId;
    }

    public void setLogId(int logId) {
        this.logId = logId;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    private String command;
    private String classe;
    private LocalDateTime data;

    public LogModel(String command, String classe, LocalDateTime data){
        this.command = command;
        this.classe = classe;
        this.data = data;
    }

    public LocalDateTime getTimeNow(){
        return LocalDateTime.now();
    }

    public LogModel(){}
}