package com.training.student.repository;

import com.training.student.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import java.sql.PreparedStatement;
import java.sql.Statement;

import java.util.List;

@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private final JdbcTemplate jdbcTemplate;

    public StudentRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
public void save(Student student) {

    String sql = "INSERT INTO students (name, email) VALUES (?, ?)";

    KeyHolder keyHolder = new GeneratedKeyHolder();

    jdbcTemplate.update(connection -> {

        PreparedStatement ps = connection.prepareStatement(
                sql,
                Statement.RETURN_GENERATED_KEYS
        );

        ps.setString(1, student.getName());
        ps.setString(2, student.getEmail());

        return ps;

    }, keyHolder);

    if (keyHolder.getKey() != null) {
        student.setId(keyHolder.getKey().intValue());
    }
}
    @Override
    public List<Student> findAll() {

        String sql = "SELECT * FROM students";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            Student student = new Student();

            student.setId(rs.getInt("id"));
            student.setName(rs.getString("name"));
            student.setEmail(rs.getString("email"));

            return student;
        });
    }

    @Override
    public Student findById(int id) {

        String sql = "SELECT * FROM students WHERE id = ?";

        List<Student> students = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    Student student = new Student();

                    student.setId(rs.getInt("id"));
                    student.setName(rs.getString("name"));
                    student.setEmail(rs.getString("email"));

                    return student;
                },
                id
        );

        return students.isEmpty() ? null : students.get(0);
    }

    @Override
public List<Student> findByName(String name) {

    String sql =
            "SELECT id, name, email FROM students " +
            "WHERE LOWER(name) LIKE LOWER(?)";

    return jdbcTemplate.query(
            sql,
            (rs, rowNum) -> {

                Student student = new Student();

                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));

                return student;
            },
            "%" + name + "%"
    );
}
@Override
public List<Student> findAllPaginated(int page, int pageSize) {

    int offset = (page - 1) * pageSize;

    String sql =
            "SELECT id, name, email FROM students ORDER BY id LIMIT ? OFFSET ?";

    return jdbcTemplate.query(
            sql,
            (rs, rowNum) -> {

                Student student = new Student();

                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));

                return student;
            },
            pageSize,
            offset
    );
}

@Override
public int countStudents() {

    String sql = "SELECT COUNT(*) FROM students";

    Integer count = jdbcTemplate.queryForObject(sql, Integer.class);

    return count != null ? count : 0;
}

@Override
public int countGmailStudents() {

    String sql =
            "SELECT COUNT(*) FROM students WHERE LOWER(email) LIKE '%@gmail.com'";

    Integer count = jdbcTemplate.queryForObject(sql, Integer.class);

    return count != null ? count : 0;
}

@Override
public int countOtherEmailStudents() {

    String sql =
            "SELECT COUNT(*) FROM students WHERE LOWER(email) NOT LIKE '%@gmail.com'";

    Integer count = jdbcTemplate.queryForObject(sql, Integer.class);

    return count != null ? count : 0;
}

@Override
public boolean existsByEmail(String email) {

    String sql =
            "SELECT COUNT(*) FROM students WHERE LOWER(email) = LOWER(?)";

    Integer count = jdbcTemplate.queryForObject(
            sql,
            Integer.class,
            email
    );

    return count != null && count > 0;
}

    @Override
    public boolean update(Student student) {

        String sql =
                "UPDATE students SET name = ?, email = ? WHERE id = ?";

        int rows = jdbcTemplate.update(
                sql,
                student.getName(),
                student.getEmail(),
                student.getId()
        );

        return rows > 0;
    }

    @Override
    public boolean deleteById(int id) {

        String sql = "DELETE FROM students WHERE id = ?";

        int rows = jdbcTemplate.update(sql, id);

        return rows > 0;
    }
}