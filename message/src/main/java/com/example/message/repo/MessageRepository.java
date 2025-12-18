package com.example.message.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.message.entity.Message;
@Repository
public interface MessageRepository extends JpaRepository<Message,Long> {

}
