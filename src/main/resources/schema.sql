-- Đổi Collation của cột search_name sang tiếng Việt
ALTER TABLE teachers ALTER COLUMN sort_name TYPE VARCHAR(255) COLLATE "vi-VN-x-icu";

-- Đổi luôn cho cột name đầy đủ để sau này tiện so sánh phụ
ALTER TABLE teachers ALTER COLUMN name TYPE VARCHAR(255) COLLATE "vi-VN-x-icu";