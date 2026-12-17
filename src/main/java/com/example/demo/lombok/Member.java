package com.example.demo.lombok;

import lombok.*;

@Data
@AllArgsConstructor
public class Member {
    private long id;
    private String name;
    private String email;
    private Integer age;
}
