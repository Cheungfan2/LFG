package com.lfg.lfg_backend;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // 【魔法標籤 1】告訴資料庫：請幫我把這個類別變成一張資料表！
public class Post {

    @Id // 【魔法標籤 2】告訴資料庫：這是每一筆資料的「身分證字號 (主鍵)」
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 讓資料庫自動幫每一篇文章編號 (1, 2, 3...)
    private Long id;

    // 以下是原本就有的資料欄位
    private String game;
    private String req;
    private String contact;
    private String msg;
    private String time;

    // --- 以下是 Getters 和 Setters ---
    // (新增了 id 的 getter 和 setter)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getGame() { return game; }
    public void setGame(String game) { this.game = game; }

    public String getReq() { return req; }
    public void setReq(String req) { this.req = req; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
}