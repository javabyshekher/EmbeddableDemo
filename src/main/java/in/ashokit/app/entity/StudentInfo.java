package in.ashokit.app.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class StudentInfo {
    @EmbeddedId
    private StudentComposite compositeId;
    private String name;
    private Integer marks;
}
