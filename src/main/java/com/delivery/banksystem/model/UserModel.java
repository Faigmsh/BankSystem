package com.delivery.banksystem.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name="users")
public class UserModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id")
private Integer id;
    @Column(name="user_account",unique = true)
private String userAccount;
    @Column(name="user_name",length = 20,nullable = false)
    private String userName;
    @Column(name="user_surname",length = 20,nullable = false)
    private String userSurname;
    @Column (name="user_infoWork",length = 50,nullable = false)
    private String userInfoWork;
}
