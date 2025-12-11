package com.cpg.code_analyzer;

import org.springframework.data.neo4j.repository.Neo4jRepository;

public interface ClassNodeRepository extends Neo4jRepository<MethodNode, Long> {

}
