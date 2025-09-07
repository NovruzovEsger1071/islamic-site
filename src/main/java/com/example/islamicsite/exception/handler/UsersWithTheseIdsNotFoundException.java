package com.example.islamicsite.exception.handler;

import com.example.islamicsite.common.SelectIds;
import lombok.Getter;

@Getter
public class UsersWithTheseIdsNotFoundException extends RuntimeException {
  private SelectIds selectIds;

  public UsersWithTheseIdsNotFoundException(SelectIds selectIds) {
    super("Users with given IDs not found");
    this.selectIds = selectIds;
  }

}
