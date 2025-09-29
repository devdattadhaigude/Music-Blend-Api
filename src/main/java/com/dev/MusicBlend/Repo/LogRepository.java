package com.dev.MusicBlend.Repo;

import com.dev.MusicBlend.Models.LogModel;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogRepository extends CrudRepository<LogModel,Integer> {
}
