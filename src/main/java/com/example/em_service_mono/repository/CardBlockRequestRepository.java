package com.example.em_service_mono.repository;

import com.example.em_service_mono.data.entity.CardBlockRequest;
import org.springframework.data.repository.RepositoryDefinition;

import java.util.UUID;

@RepositoryDefinition(idClass = UUID.class, domainClass = CardBlockRequest.class)
public interface CardBlockRequestRepository {

    void save(CardBlockRequest request);
}
