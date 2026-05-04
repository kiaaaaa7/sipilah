package com.sipilah.sipilah.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sipilah.sipilah.model.Transaksi;

import java.util.List;

public interface RepoTransaksi extends JpaRepository<Transaksi, Long> {

    List<Transaksi> findByPenggunaId(Long penggunaId);

    List<Transaksi> findByTanggalSetor(String tanggal);

}