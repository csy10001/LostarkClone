package com.lostarkddalkkag.lostarkclone.domain.user.repository;

import com.lostarkddalkkag.lostarkclone.domain.user.entity.User;
import com.lostarkddalkkag.lostarkclone.domain.user.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {

    /**
     * 사용자 ID로 역할 목록 조회
     */
    List<UserRole> findByUser(User user);

    /**
     * 사용자 ID와 역할명으로 조회
     */
    @Query("SELECT ur FROM UserRole ur WHERE ur.user = :user AND ur.roleName = :roleName")
    UserRole findByUserAndRoleName(@Param("user") User user,
                                   @Param("roleName") UserRole.RoleName roleName);

    /**
     * 사용자의 역할명 목록 조회
     */
    @Query("SELECT ur.roleName FROM UserRole ur WHERE ur.user = :user")
    List<UserRole.RoleName> findRoleNamesByUser(@Param("user") User user);
}
