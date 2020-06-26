package com.globant.brainwaves.commons.persistence.cache.repository;

import com.globant.brainwaves.commons.persistence.cache.domain.OffsetData;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OffsetRepository extends CrudRepository<OffsetData, String> {
    OffsetData findFirstByConsumerIdAndTopic(String consumerId,String topic);
}
