package app.vercel.onglardospets.api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "admin")
@Getter
@Setter
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column
    private UUID id;

    @Column(nullable = false, unique = true, length = 100)
    private String usuario;
    @Column(nullable = false, length = 255)
    private String senhaHash;

    protected Admin(){
        
    }

}
