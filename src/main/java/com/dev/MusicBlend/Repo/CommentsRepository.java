package com.dev.MusicBlend.Repo;

import com.dev.MusicBlend.Models.CommentsModel;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentsRepository extends CrudRepository<CommentsModel,Integer> {


}
