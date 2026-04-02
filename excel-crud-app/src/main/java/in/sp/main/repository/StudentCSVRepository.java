package in.sp.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.StudentCSV;

@Repository
public interface StudentCSVRepository extends JpaRepository<StudentCSV, Long> {
}