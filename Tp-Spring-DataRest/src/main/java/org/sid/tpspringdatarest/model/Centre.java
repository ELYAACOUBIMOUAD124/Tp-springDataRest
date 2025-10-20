package org.sid.tpspringdatarest.model;


import jakarta.persistence.*;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Centre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomCentre;

    private String adresse;
    @OneToMany(mappedBy = "centre", fetch = FetchType.LAZY)
    private List<Etudiant> etudiants;

}

