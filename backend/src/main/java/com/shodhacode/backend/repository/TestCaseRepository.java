package com.shodhacode.backend.repository;

import com.shodhacode.backend.model.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TestCaseRepository extends JpaRepository<TestCase, Long> {}
