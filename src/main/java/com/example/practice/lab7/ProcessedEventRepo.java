package com.example.practice.lab7;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessedEventRepo extends JpaRepository<ProcessedEvent, String> {}
