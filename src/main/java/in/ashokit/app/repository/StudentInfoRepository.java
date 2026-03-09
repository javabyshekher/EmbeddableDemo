package in.ashokit.app.repository;

import in.ashokit.app.entity.StudentComposite;
import in.ashokit.app.entity.StudentInfo;
import org.springframework.data.repository.CrudRepository;

public interface StudentInfoRepository extends CrudRepository<StudentInfo, StudentComposite> {
}
