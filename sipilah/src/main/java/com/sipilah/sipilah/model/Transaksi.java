package com.sipilah.sipilah.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Transaksi extends EntitasDasar {

    @ManyToOne
    private Pengguna pengguna;

    @ManyToOne
    private JenisSampah jenisSampah;

    private Double berat;
    private String tanggalSetor;
    private String keterangan;
}