package in.kuru.AMS.repository;

import in.kuru.AMS.entities.Applicant;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface ApplicantPagingAndSortingRepository extends PagingAndSortingRepository<Applicant, Long> {
}
