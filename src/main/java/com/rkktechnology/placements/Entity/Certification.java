package com.rkktechnology.placements.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Embeddable
public class Certification {

    @Column(name = "certificate_name")
    private String name;

    @Column(name = "issuer")
    private String issuer;
}