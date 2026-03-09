package in.ashokit.app.runner;

import in.ashokit.app.entity.Address;
import in.ashokit.app.entity.StudentComposite;
import in.ashokit.app.entity.StudentInfo;
import in.ashokit.app.entity.User;
import in.ashokit.app.repository.StudentInfoRepository;
import in.ashokit.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyRunner implements ApplicationRunner {
    @Autowired
    UserRepository repo;

    @Autowired
    StudentInfoRepository repo1;
    @Override
    public void run(ApplicationArguments args) throws Exception {
//        saveUser();
//        fetchUser();
        saveStudentInfo();
    }

    private void saveStudentInfo() {
        StudentComposite composite = new StudentComposite(102, "A");
        StudentInfo si = new StudentInfo(composite, "David", 500);
        repo1.save(si);
    }

    private void fetchUser() {
        repo.findById(1).ifPresent(System.out::println);
    }

    private void saveUser() {
        Address address = new Address("5-1-116", "Hyderabad", 500018);
        User user = new User(2, "John", address);
        repo.save(user);
    }
}
