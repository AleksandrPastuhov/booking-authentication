package authentication.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Collection;
import java.util.UUID;

@Entity
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="login", unique = true)
    @Setter
    @Getter
    private String login;

    @Column(name="password")
    @Setter
    @Getter
    private String password;

    @Column(name="username", unique = true)
    @Getter
    private UUID username;

    @ManyToMany
    @JoinTable (
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @Setter
    @Getter
    private Collection<Role> roles;

    public User() {}

    public User(String login, String password) {
        this.login = login;
        this.password = password;
    }

    @PrePersist
    private void setUsername() {
        if(username == null)
            username = UUID.randomUUID();
    }
}
