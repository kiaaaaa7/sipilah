package com.sipilah.sipilah.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sipilah.sipilah.model.Pengguna;
import java.util.List;

public interface RepoPengguna extends JpaRepository<Pengguna, Long> {

    List<Pengguna> findByNamaContaining(String nama);

}