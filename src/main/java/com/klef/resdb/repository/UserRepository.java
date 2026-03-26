
package com.klef.resdb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsd.restdb.entity.User;
import java.util.List;
public interface UserRepository extends JpaRepository<User, Integer> {

    List<User> findByNameContainingIgnoreCase(String name);

}