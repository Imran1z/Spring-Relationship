package com.socialmedia.Social.Media.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
public class SocialUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//“mappedBy” means don’t create a foreign key here
//Social user owns the relationship
    @OneToOne(mappedBy = "socialUser")
//    @JoinColumn(name = "social_profile")
    private SocialProfile socialProfile;
}
