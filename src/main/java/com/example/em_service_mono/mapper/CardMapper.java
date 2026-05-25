package com.example.em_service_mono.mapper;

import com.example.em_service_mono.data.dto.request.CardRequestDto;
import com.example.em_service_mono.data.dto.response.CardBalanceResponseDto;
import com.example.em_service_mono.data.dto.response.CardResponseDto;
import com.example.em_service_mono.data.entity.Card;
import org.mapstruct.BeanMapping;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CardMapper {

    @BeanMapping(builder = @Builder(disableBuilder = true))
    Card toCard(CardRequestDto cardRequestDto);

    @Mapping(source = "owner.id", target = "ownerId")
    CardResponseDto toDto(Card card);

    CardBalanceResponseDto toBalanceDto(Card card);
}
