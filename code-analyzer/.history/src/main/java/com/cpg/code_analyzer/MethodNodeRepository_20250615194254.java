package com.cpg.code_analyzer;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MethodNodeRepository extends Neo4jRepository<MethodNode, Long> {
    MethodNode findByName(String name);
}
