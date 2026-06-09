package com.example.testrest.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.proxy.HibernateProxy;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
@Entity
@Table(name = "comment_entity")
public class CommentModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long commentId;

    @Column(name = "comment_description")
    private String commentDescription;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "news_model_user_id")
    private NewsModel newsModel;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void time(){
        createdAt = LocalDateTime.now();
    }


    @Override
    public final boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null) {
            return false;
        }
        Class<?> objectEffectiveClass = o instanceof HibernateProxy proxy ? proxy.getHibernateLazyInitializer().getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy proxy ? proxy.getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != objectEffectiveClass) {
            return false;
        }
        CommentModel that = (CommentModel) o;
        return getCommentId() != null && Objects.equals(getCommentId(), that.getCommentId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy proxy ? proxy.getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}