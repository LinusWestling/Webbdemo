package org.example.webbdemo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// import org.springframework.data.repository.ListCrudRepository;
// import org.springframework.data.repository.ListPagingAndSortingRepository;

@Repository
public interface MusicRepository extends JpaRepository<MusicEntity, Long>
        /*, ListCrudRepository<MusicEntity, Long>, ListPagingAndSortingRepository<MusicEntity, Long> */ {

    Page<MusicEntity> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
