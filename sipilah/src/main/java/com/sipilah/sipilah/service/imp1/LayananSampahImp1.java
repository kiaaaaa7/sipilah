package com.sipilah.sipilah.service.imp1;

import org.springframework.stereotype.Service;
import java.util.List;

import com.sipilah.sipilah.model.*;
import com.sipilah.sipilah.repository.*;
import com.sipilah.sipilah.service.LayananSampah;

@Service
public class LayananSampahImp1 implements LayananSampah {

    private final RepoPengguna penggunaRepo;
    private final RepoTransaksi transaksiRepo;

    public LayananSampahImp1(RepoPengguna p, RepoTransaksi t) {
        this.penggunaRepo = p;
        this.transaksiRepo = t;
    }

    public List<Pengguna> getPengguna() {
        return penggunaRepo.findAll();
    }

    public Pengguna simpanPengguna(Pengguna p) {
        return penggunaRepo.save(p);
    }

    public List<Transaksi> getTransaksi() {
        return transaksiRepo.findAll();
    }

    public Transaksi simpanTransaksi(Transaksi t) {
        return transaksiRepo.save(t);
    }

    public Double totalSampah() {
        return transaksiRepo.findAll()
                .stream()
                .mapToDouble(Transaksi::getBerat)
                .sum();
    }
}