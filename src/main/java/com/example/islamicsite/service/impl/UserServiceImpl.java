package com.example.islamicsite.service.impl;

import com.example.islamicsite.common.SelectIds;
import com.example.islamicsite.domain.User;
import com.example.islamicsite.exception.error.ErrorMessage;
import com.example.islamicsite.exception.handler.UserNotFoundException;
import com.example.islamicsite.exception.handler.UsersWithTheseIdsNotFoundException;
import com.example.islamicsite.mappers.UserMapper;
import com.example.islamicsite.model.user.request.UserCreateRequest;
import com.example.islamicsite.model.user.request.UserUpdateRequest;
import com.example.islamicsite.model.user.response.UserCreateResponse;
import com.example.islamicsite.model.user.response.UserReadResponse;
import com.example.islamicsite.model.user.response.UserUpdateResponse;
import com.example.islamicsite.repository.UserRepository;
import com.example.islamicsite.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserCreateResponse create(UserCreateRequest createRequest) {
        User user = userMapper.createRequestToEntity(createRequest);
        userRepository.save(user);
        return userMapper.entityToCreateResponse(user);
    }

    @Override
    public List<UserReadResponse> getByIds(SelectIds selectIds) {
        List<Long> ids = selectIds.getIds();
        List<Long> notFoundedIds = new ArrayList<>();
        SelectIds selectIds1 = new SelectIds();
        selectIds1.setIds(notFoundedIds);
        for (Long id : ids) {
            if (!userRepository.existsById(id)) {
                notFoundedIds.add(id);
            }
        }
        if (!notFoundedIds.isEmpty()) {
            throw new UsersWithTheseIdsNotFoundException(selectIds1);
        }
        List<UserReadResponse> result = new ArrayList<>();
        for (Long id: ids){
            UserReadResponse response = getId(id);
            result.add(response);
        }
        return result;
    }


    @Override
    public UserReadResponse getId(Long id) {
        User foundedUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessage.USER_NOT_FOUND, HttpStatus.NOT_FOUND.name()));

        return userMapper.entityToReadResponse(foundedUser);

    }


    @Override
    public List<UserReadResponse> getAll() {
        List<User> userList = userRepository.findAll();

        return userList.stream()
                .map(userMapper::entityToReadResponse)
                .toList();
    }


    @Override
    public UserUpdateResponse update(Long id, UserUpdateRequest updateRequest) {
        User foundedUser = userRepository
                .findById(id).orElseThrow(() -> new UserNotFoundException(ErrorMessage.USER_NOT_FOUND, HttpStatus.NOT_FOUND.name()));
        User savedUser = userMapper.updateRequestToEntity(updateRequest);
        savedUser.setId(foundedUser.getId());
        userRepository.save(savedUser);

        return userMapper.entityToUpdateResponse(savedUser);
    }

    @Override
    public void delete(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessage.USER_NOT_FOUND, HttpStatus.NOT_FOUND.name()));
        userRepository.deleteById(user.getId());
    }

}
