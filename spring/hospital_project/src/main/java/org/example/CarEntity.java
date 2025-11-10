package org.example;


import javax.persistence.*;

@Entity
@Table(name = "car")
public class CarEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "car_name")
    @Enumerated(EnumType.STRING)
    private Car car;

    @Column(name = "code")
    private String code;

    @ManyToOne
    private HospitalEntity hospital;

    public void setId(Integer id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setHospital(HospitalEntity hospital) {
        this.hospital = hospital;
    }

    public void setCar(Car car) {
        this.car = car;
    }
}
