package in.kuru.AMS.repository;

import in.kuru.AMS.entities.Applicant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicantRepository extends JpaRepository<Applicant, Long>
{
    List<Applicant> findByNameAndStatus(String name, String status);
    List<Applicant> findByStatus(String status);

}
