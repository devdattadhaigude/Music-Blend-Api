package com.dev.MusicBlend.Repo;

import com.dev.MusicBlend.Models.User_Info;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserInfoRepository extends CrudRepository<User_Info, Integer> {
}
