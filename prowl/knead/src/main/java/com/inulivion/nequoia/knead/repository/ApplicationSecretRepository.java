package com.inulivion.nequoia.knead.repository;

import com.inulivion.nequoia.knead.entity.ApplicationSecret;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationSecretRepository extends JpaRepository<ApplicationSecret, String> {
}
