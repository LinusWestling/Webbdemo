package org.example.webbdemo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MusicRepository extends JpaRepository<MusicEntity, Long> {

    Page<MusicEntity> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
