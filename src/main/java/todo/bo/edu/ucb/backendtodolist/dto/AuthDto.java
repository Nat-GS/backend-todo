package todo.bo.edu.ucb.backendtodolist.dto;

import jakarta.persistence.*;

@Entity
@Table(name = "auth")
public class AuthDto {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id_auth;
    @ManyToOne
    @JoinColumn(name = "id_userinfo")
    private UserinfoDto userinfoDto;
    private String username;
    private String password;

    public AuthDto(UserinfoDto userinfoDto, String username, String password) {
        this.userinfoDto = userinfoDto;
        this.username = username;
        this.password = password;
    }

    public AuthDto() {}

    public UserinfoDto getUserinfoDto() {
        return userinfoDto;
    }

    public void setUserinfoDto(UserinfoDto userinfoDto) {
        this.userinfoDto = userinfoDto;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
