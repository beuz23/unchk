package com.unchk.repository;

import com.unchk.models.Grade;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GradeRepository
        extends JpaRepository<Grade, Long> {

    @Query("""
        SELECT AVG(g.grade)
        FROM Grade g
        WHERE g.studentName = :studentName
    """)
    Double getAverageByStudent(
            @Param("studentName")
            String studentName
    );

    @Query("""
        SELECT g.studentName,
               AVG(g.grade)
        FROM Grade g
        GROUP BY g.studentName
        ORDER BY AVG(g.grade) DESC
    """)
    List<Object[]> getRanking();

}