package com.aravind.cruddemo.repository;

import com.aravind.cruddemo.entity.Clan;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.Optional;

@Repository
public interface MainRepository extends CrudRepository<Clan,Integer> {
    Optional<Clan> findByName(String name);
    @Transactional
    @Modifying
    @Query("UPDATE Clan c1 SET c1.name=:name, c1.created_at=:created_at WHERE c1.id=:id")
    int updateClan(@Param("id") int id,
                   @Param("name") String name,
                   @Param("created_at")Timestamp created_at);
}
