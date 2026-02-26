package in.redis.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.redis.main.entity.user;
@Repository
public interface UserRepository extends JpaRepository<user, Long>{

}
