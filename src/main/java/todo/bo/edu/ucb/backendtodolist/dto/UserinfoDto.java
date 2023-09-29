package todo.bo.edu.ucb.backendtodolist.dto;

import jakarta.persistence.*;

@Entity
@Table (name = "userinfo")
public class UserinfoDto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) //para generar automaticamente el id
    private int id_userinfo;
    private String name;
    private String gmail;

    public UserinfoDto(int id_userinfo, String name, String gmail) {
        this.id_userinfo = id_userinfo;
        this.name = name;
        this.gmail = gmail;
    }

    public UserinfoDto() {

    }

    public int getId_userinfo() {
        return id_userinfo;
    }

    public void setId_userinfo(int id_userinfo) {
        this.id_userinfo = id_userinfo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }
}
