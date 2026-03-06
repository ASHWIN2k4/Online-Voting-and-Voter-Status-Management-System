//package com.example.E_Vote.Repository;
//
//import java.lang.foreign.Linker.Option;
//
//import org.apache.el.stream.Optional;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import com.example.E_Vote.Entity.UserYearStatusEntity;
//
//public interface UserYearStatusRepository extends JpaRepository<UserYearStatusEntity, Integer> {
//
//	Optional<UserYearStatusEntity> findByUserIdAndYear(int userId, int year);
//}


package com.example.E_Vote.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.E_Vote.Entity.UserYearStatusEntity;

public interface UserYearStatusRepository extends JpaRepository<UserYearStatusEntity, Integer> {

    Optional<UserYearStatusEntity> findByUserIdAndYear(int userId, int year);
}
