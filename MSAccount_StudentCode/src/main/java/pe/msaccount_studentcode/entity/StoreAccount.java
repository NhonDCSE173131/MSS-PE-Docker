package pe.msaccount_studentcode.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "SystemAccounts")
public class StoreAccount {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer accountId;

    @Column(nullable=false, length=100)  private String username;
    @Column(nullable=false, length=255, unique = true) private String email;
    @Column(nullable=false, length=255)  private String password;
    /** 1=Admin, 2=Mod, 3=Dev, 4=Member */
    @Column(nullable=false)              private Integer role;
    @Column(nullable=false)              private Boolean isActive = true;
}
