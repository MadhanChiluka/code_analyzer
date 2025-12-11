package com.cpg.code_analyzer;

import static org.mockito.Mockito.calls;

import java.util.HashSet;
import java.util.Set;

import org.neo4j.ogm.annotation.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

@Node("Method")
public class MethodNode {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @Relationship(type = "CALLS", direction = Relationship.Direction.OUTGOING)
    private Set<MethodNode> calls = new HashSet<>();

    public MethodNode(String name) {
        this.name = name;
    }

    public MethodNode() {

    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void addCall(MethodNode method) {
        calls.add(method);
    }

    public Set<MethodNode> getCalls() {
        return calls;
    }

}
