package com.compiler.repository;

import com.compiler.model.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TestCaseRepository extends JpaRepository<TestCase, Long> {
    // Changed Long to String here!
    List<TestCase> findByProblemId(String problemId);
}