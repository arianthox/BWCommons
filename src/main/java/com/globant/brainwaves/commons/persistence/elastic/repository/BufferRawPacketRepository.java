package com.globant.brainwaves.commons.persistence.elastic.repository;

import com.globant.brainwaves.commons.persistence.elastic.domain.BufferRawData;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BufferRawPacketRepository extends ElasticsearchRepository<BufferRawData, String> {

    Optional<List<BufferRawData>> findAllByDeviceId(String deviceId);

}
