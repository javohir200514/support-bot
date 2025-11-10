package org.example;

import javax.persistence.*;

@Entity
@Table(name = "address")
public class AddressEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "country")
    private String country;
    @Column(name = "region")
    private String region;
    @Column(name = "district")
    private String district;

    @OneToOne
    @JoinColumn(name = "individual_person")
    private IndividualPersonEntity individualPerson;


    public void setId(Integer id) {
        this.id = id;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public void setIndividualPerson(IndividualPersonEntity individualPerson) {
        this.individualPerson = individualPerson;
    }
}
