package com.dev.MusicBlend.Repo;

import com.dev.MusicBlend.Models.ProductModel;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductModelRepository extends CrudRepository<ProductModel, Integer> {
}
