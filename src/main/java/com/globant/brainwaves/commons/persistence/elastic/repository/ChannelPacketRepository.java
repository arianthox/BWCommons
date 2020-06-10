package com.globant.brainwaves.commons.persistence.elastic.repository;

import com.globant.brainwaves.commons.persistence.elastic.domain.ChannelData;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChannelPacketRepository extends ElasticsearchRepository<ChannelData, String> {

    Optional<List<ChannelData>> findAllByDeviceId(String deviceId);

}
