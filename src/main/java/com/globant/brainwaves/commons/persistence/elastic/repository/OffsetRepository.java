package com.globant.brainwaves.commons.persistence.elastic.repository;

import com.globant.brainwaves.commons.persistence.elastic.domain.OffsetData;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OffsetRepository extends ElasticsearchRepository<OffsetData, String> {
    OffsetData findFirstByConsumerIdAndTopic(String consumerId,String topic);
}
