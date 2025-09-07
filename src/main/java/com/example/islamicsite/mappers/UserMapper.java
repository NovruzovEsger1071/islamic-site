package com.example.islamicsite.mappers;

import com.example.islamicsite.domain.User;
import com.example.islamicsite.model.user.request.UserCreateRequest;
import com.example.islamicsite.model.user.request.UserUpdateRequest;
import com.example.islamicsite.model.user.response.*;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)

public interface UserMapper {

    User createRequestToEntity(UserCreateRequest createRequest);

    UserCreateResponse entityToCreateResponse(User user);

    UserReadResponse entityToReadResponse(User user);

    User updateRequestToEntity(UserUpdateRequest updateRequest);

    UserUpdateResponse entityToUpdateResponse(User user);

}
