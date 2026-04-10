package de.hainam.app.learn.springboot.database.repository;

import de.hainam.app.learn.springboot.database.entity.UserEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
  boolean existsByEmail(final String email);

  Optional<UserEntity> findByEmail(final String email);

  boolean existsByEmailAndIdNot(final String email, final Long id);
}
