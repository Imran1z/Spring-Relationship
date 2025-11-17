package com.socialmedia.Social.Media.models;

import jakarta.persistence.*;

@Entity
public class Post  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private SocialUser socialUser;

}
