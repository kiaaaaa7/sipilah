package com.sipilah.sipilah.service;

import java.util.List;
import com.sipilah.sipilah.model.*;

public interface LayananSampah {

    List<Pengguna> getPengguna();
    Pengguna simpanPengguna(Pengguna p);

    List<Transaksi> getTransaksi();
    Transaksi simpanTransaksi(Transaksi t);

    Double totalSampah();
}