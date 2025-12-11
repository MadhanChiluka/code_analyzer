package com.cpg.code_analyzer;

import java.util.HashSet;
import java.util.Set;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

@Node("Class")
public class ClassNode {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @Relationship(type = " HAS_METHOD", direction = Relationship.Direction.OUTGOING)
    private Set<MethodNode> methods = new HashSet<>();

    public ClassNode(String name) {
        this.name = name;
    }

    private void addMethod(MethodNode methodNode) {
        methods.add(methodNode);
    }

    public ClassNode() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<MethodNode> getMethods() {
        return methods;
    }

}
