package in.amit.fitness.repository;

import in.amit.fitness.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String>{          // yaha input me jiske liye repository banaye hai and uska primary key ka type
}
