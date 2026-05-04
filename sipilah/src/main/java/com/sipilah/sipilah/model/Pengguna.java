package com.sipilah.sipilah.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Pengguna extends EntitasDasar {
    private String nama;
    private String alamat;
    private String noTelepon;
    private String rtRw;
}