package org.example.repository;

import org.example.entity.Record;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecordDataJPARepository extends CrudRepository<Record, Integer> {
    @Query("select r from Record r where r.title = :title ")
    List<Record> findByTitle(@Param("title") String title);
}
