package org.sid.tpspringdatarest;

import org.sid.tpspringdatarest.model.Centre;

import org.sid.tpspringdatarest.enums.Genre;
import org.sid.tpspringdatarest.model.Etudiant;
import org.sid.tpspringdatarest.repository.CentreRepository;
import org.sid.tpspringdatarest.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpSpringDataRestApplication implements CommandLineRunner {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private CentreRepository centreRepository;

    public static void main(String[] args) {
        SpringApplication.run(TpSpringDataRestApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Centre c1 = Centre.builder()
                .nomCentre("Centre Casablanca")
                .adresse("Zerktouni")
                .build();

        Centre c2 = Centre.builder()
                .nomCentre("Centre Rabat")
                .adresse("Avenue Mohammed 5")
                .build();

        centreRepository.save(c1);
        centreRepository.save(c2);

        Etudiant et1 = Etudiant.builder()
                .nom("elyaacoubi")
                .prenom("mouad")
                .genre(Genre.Homme)
                .build();
        Etudiant et2 = Etudiant.builder()
                .nom("wafaa")
                .prenom("benchakroun")
                .genre(Genre.Homme)
                .build();
        Etudiant et3 = Etudiant.builder()
                .nom("mounir")
                .prenom("mounir")
                .genre(Genre.Homme)
                .build();

        etudiantRepository.save(et1);
        etudiantRepository.save(et2);
        etudiantRepository.save(et3);


    }
}
