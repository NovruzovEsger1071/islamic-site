package com.example.islamicsite.service;

import com.example.islamicsite.common.SelectIds;
import com.example.islamicsite.domain.User;
import com.example.islamicsite.model.user.request.UserCreateRequest;
import com.example.islamicsite.model.user.request.UserUpdateRequest;
import com.example.islamicsite.model.user.response.*;
import java.util.List;

public interface UserService {

    UserCreateResponse create(UserCreateRequest createRequest);

    UserReadResponse getId(Long id);

    List<UserReadResponse> getByIds(SelectIds selectIds);

    List<UserReadResponse> getAll();

    UserUpdateResponse update(Long id , UserUpdateRequest updateRequest);

    void delete (Long id);

}
