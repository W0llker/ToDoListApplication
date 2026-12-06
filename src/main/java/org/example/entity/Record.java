package org.example.entity;

import lombok.Data;

import jakarta.persistence.*;


@Entity
@Table(name = "records")
//@EntityListeners(AuditingEntityListener.class)
@Data
public class Record {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;

    @Column(name = "title", nullable = false, length = 100)
    public String title;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    public RecordStatus status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

//    @CreatedDate
//    @Temporal(TemporalType.TIMESTAMP)
//    private Date createDate;

    public Record() {
    }

    public Record(String title, User user) {
        this.user = user;
        this.title = title;
        this.status = RecordStatus.ACTIVE;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public RecordStatus getStatus() {
        return status;
    }

    public void setStatus(RecordStatus status) {
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
