package com.cpg.code_analyzer;

import org.neo4j.ogm.annotation.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Node;

import nonapi.io.github.classgraph.json.Id;

@Node("Class")
public class ClassNode {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
}
