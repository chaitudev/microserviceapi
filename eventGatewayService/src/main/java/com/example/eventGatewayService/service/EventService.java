package com.example.eventGatewayService.service;

import com.example.eventGatewayService.client.AccountServiceClient;
import com.example.eventGatewayService.dto.ApplyTransactionRequest;
import com.example.eventGatewayService.dto.EventRequest;
import com.example.eventGatewayService.dto.EventResponse;
import com.example.eventGatewayService.model.EventEntity;
import com.example.eventGatewayService.model.EventType;
import com.example.eventGatewayService.repository.EventRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository repository;
    private final AccountServiceClient client;
    private final ObjectMapper mapper;

    public EventService(
            EventRepository repository,
            AccountServiceClient client,
            ObjectMapper mapper) {

        this.repository = repository;
        this.client = client;
        this.mapper = mapper;
    }

    public EventResponse create(
            EventRequest request)
            throws Exception {

        var existing =
                repository.findByEventId(
                        request.getEventId());

        if(existing.isPresent()) {

            EventEntity e = existing.get();

            return new EventResponse(
                    e.getEventId(),
                    e.getAccountId(),
                    e.getType().name(),
                    e.getAmount(),
                    e.getCurrency(),
                    e.getEventTimestamp()
            );
        }

        EventEntity entity = new EventEntity();

        entity.setEventId(request.getEventId());
        entity.setAccountId(request.getAccountId());
        entity.setAmount(request.getAmount());
        entity.setCurrency(request.getCurrency());
        entity.setType(
                EventType.valueOf(
                        request.getType()
                )
        );

        entity.setEventTimestamp(
                request.getEventTimestamp());

        entity.setMetadata(
                mapper.writeValueAsString(
                        request.getMetadata())
        );

        repository.save(entity);

        client.applyTransaction(
                request.getAccountId(),
                new ApplyTransactionRequest(
                        request.getEventId(),
                        request.getAccountId(),
                        request.getType(),
                        request.getAmount(),
                        request.getEventTimestamp()
                )
        );

        return new EventResponse(
                entity.getEventId(),
                entity.getAccountId(),
                entity.getType().name(),
                entity.getAmount(),
                entity.getCurrency(),
                entity.getEventTimestamp()
        );
    }

    public EventEntity getByEventId(
            String eventId) {

        return repository
                .findByEventId(eventId)
                .orElseThrow();
    }

    public List<EventEntity> getByAccount(
            String accountId) {

        return repository
                .findByAccountIdOrderByEventTimestampAsc(
                        accountId);
    }
}