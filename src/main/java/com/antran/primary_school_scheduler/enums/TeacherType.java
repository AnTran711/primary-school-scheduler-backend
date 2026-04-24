package com.antran.primary_school_scheduler.enums;

public enum TeacherType {
    HOMEROOM_TEACHER("CHUNHIEM", "Giáo viên chủ nhiệm"),
    FREELANCE_TEACHER("TUDO", "Giáo viên tự do"),
    SUBJECT_TEACHER("BOMON", "Giáo viên bộ môn");

    private final String code;
    private final String description;

    TeacherType(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}
