package com.code.analyzer.model;

import lombok.*;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

@Node("CodeNode")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CodeNode {

    @Id @GeneratedValue
    private Long id;

    private String type;
    private String name;
    private String code;
    private String location;
}