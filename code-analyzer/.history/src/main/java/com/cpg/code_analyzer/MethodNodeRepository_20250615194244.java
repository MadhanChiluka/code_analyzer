package com.cpg.code_analyzer;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MethodNodeRepository extends Neo4jRepository<MethodNode, Long> {
    List<MethodNode> findByName(String name);
}
