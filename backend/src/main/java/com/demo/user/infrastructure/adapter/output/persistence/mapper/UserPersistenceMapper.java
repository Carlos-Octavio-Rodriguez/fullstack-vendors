package com.demo.user.infrastructure.adapter.output.persistence.mapper;

import com.demo.user.domain.model.User;
import com.demo.user.infrastructure.adapter.output.persistence.entity.UserEntity;

public class UserPersistenceMapper {

    public UserEntity toEntity(User user){
        return new UserEntity(
                user.id(),
                user.username(),
                user.email(),
                user.password(),
                user.roleId(),
                user.enabled()
        );
    }

    public User toDomain(UserEntity userEntity){
        return new User(
                userEntity.getId(),
                userEntity.getUsername(),
                userEntity.getEmail(),
                userEntity.getPassword(),
                userEntity.getRoleId(),
                userEntity.isEnabled()
        );
    }
}
