package com.example.em_service_mono.mapper;

import com.example.em_service_mono.data.entity.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    default String toName(Role role) {
        return role != null ? role.getName() : null;
    }
}
