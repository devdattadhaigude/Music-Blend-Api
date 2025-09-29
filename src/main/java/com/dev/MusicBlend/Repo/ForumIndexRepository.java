package com.dev.MusicBlend.Repo;

import com.dev.MusicBlend.Models.ForumIndexModel;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ForumIndexRepository extends CrudRepository<ForumIndexModel, Integer> {
}
