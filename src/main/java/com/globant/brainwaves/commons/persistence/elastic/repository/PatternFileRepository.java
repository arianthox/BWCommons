package com.globant.brainwaves.commons.persistence.elastic.repository;

import com.globant.brainwaves.commons.persistence.elastic.domain.PatternFileData;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatternFileRepository extends ElasticsearchRepository<PatternFileData, String> {

    Optional<List<PatternFileData>> findByType(String type);

    Optional<PatternFileData> findByName(String name);

    void deleteByName(String name);


}
