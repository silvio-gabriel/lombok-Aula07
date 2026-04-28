package com.projControl.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projControl.entity.ClienteEntity;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Long>{

}
