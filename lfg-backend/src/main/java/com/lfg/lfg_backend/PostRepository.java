package com.lfg.lfg_backend;

import org.springframework.data.jpa.repository.JpaRepository;

// 繼承 JpaRepository，並告訴它我們要管理的實體是 <Post>, 而它的身分證(主鍵)型態是 <Long>
public interface PostRepository extends JpaRepository<Post, Long> {
    // 沒錯！裡面完全是空的！
    // Spring Boot 啟動時，會自動幫你生成所有寫入、讀取、刪除資料庫的底層程式碼。
}