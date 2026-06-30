package com.github.hienlamdev.subject1.repositories;

import com.github.hienlamdev.subject1.models.Task;
import com.github.hienlamdev.subject1.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();


    public TaskRepository(UserRepository userRepository) {
        User u1 = userRepository.findById(1);
        User u2 = userRepository.findById(2);
        User u3 = userRepository.findById(3);

        // Hardcode ít nhất 10 tasks
        tasks.add(new Task(1, "Setup Project", "Khởi tạo dự án Spring Boot", "HIGH", u1));
        tasks.add(new Task(2, "Design Database", "Thiết kế thực thể User và Task", "HIGH", u1));
        tasks.add(new Task(3, "Implement Repo", "Viết lớp UserRepository ảo", "MEDIUM", u2));
        tasks.add(new Task(4, "Implement Service", "Xây dựng tầng nghiệp vụ Service", "MEDIUM", u2));
        tasks.add(new Task(5, "Create Controller", "Viết API endpoints REST", "MEDIUM", u3));
        tasks.add(new Task(6, "Unit Test API", "Kiểm thử các API trả về danh sách", "LOW", u3));
        tasks.add(new Task(7, "Fix Driver Bug", "Sửa lỗi kết nối PostgreSQL", "HIGH", u1));
        tasks.add(new Task(8, "Write Documents", "Viết tài liệu hướng dẫn bài tập", "LOW", u2));
        tasks.add(new Task(9, "Refactor Code", "Tối ưu hóa các hàm trung gian", "MEDIUM", u1));
        tasks.add(new Task(10, "Deploy Docker", "Đóng gói ứng dụng chạy thử", "LOW", u3));
    }

    public List<Task> findAll() {
        return tasks;
    }
}
