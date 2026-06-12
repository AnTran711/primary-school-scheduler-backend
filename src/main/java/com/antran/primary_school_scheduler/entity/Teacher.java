package com.antran.primary_school_scheduler.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "teachers")
public class Teacher extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    String id;

    @Column(name = "name", nullable = false)
    String name;

    @Column(name = "lessons_per_week", nullable = false)
    int numberOfLessonsPerWeek;

    // Cột ẩn dùng để sắp xếp (Database sẽ lưu trữ, nhưng không cần show ra ngoài API)
    @Column(name = "sort_name")
    String sortName;

    // --- Hàm tự động cắt chuỗi trước khi lưu vào DB ---
    @PrePersist
    @PreUpdate
    private void generateSortName() {
        if (this.name != null && !this.name.trim().isEmpty()) {
            String trimmedName = this.name.trim();
            int lastSpaceIndex = trimmedName.lastIndexOf(' ');
            if (lastSpaceIndex != -1) {
                // Lấy từ cuối cùng (Ví dụ: "Nguyễn Văn Anh" -> "Anh")
                this.sortName = trimmedName.substring(lastSpaceIndex + 1);
            } else {
                // Nếu tên chỉ có 1 từ (Ví dụ: "John") thì giữ nguyên
                this.sortName = trimmedName;
            }
        }
    }

}
