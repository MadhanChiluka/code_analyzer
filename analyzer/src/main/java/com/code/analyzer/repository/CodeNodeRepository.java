package com.code.analyzer.repository;

import com.code.analyzer.model.CodeNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import java.util.List;

public interface CodeNodeRepository extends Neo4jRepository<CodeNode, Long> {

    @Query("MATCH (n:CodeNode) WHERE toLower(n.name) CONTAINS toLower($q) OR toLower(n.code) CONTAINS toLower($q) RETURN n LIMIT $limit")
    List<CodeNode> searchByKeyword(String q, int limit);
}