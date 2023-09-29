package todo.bo.edu.ucb.backendtodolist.dto;

import jakarta.persistence.*;

@Entity
@Table(name = "label")
public class LabelDto {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id_label;
    String label_name;
    String label_color;
    @ManyToOne
    @JoinColumn(name = "id_userinfo")
    UserinfoDto userinfoDto;

    public LabelDto(int id_label, String label_name, String label_color, UserinfoDto userinfoDto) {
        this.id_label = id_label;
        this.label_name = label_name;
        this.label_color = label_color;
        this.userinfoDto = userinfoDto;
    }

    public LabelDto() {

    }

    public int getId_label() {
        return id_label;
    }

    public void setId_label(int id_label) {
        this.id_label = id_label;
    }

    public String getLabel_name() {
        return label_name;
    }

    public void setLabel_name(String label_name) {
        this.label_name = label_name;
    }

    public String getLabel_color() {
        return label_color;
    }

    public void setLabel_color(String label_color) {
        this.label_color = label_color;
    }

    public UserinfoDto getUserinfoDto() {
        return userinfoDto;
    }

    public void setUserinfoDto(UserinfoDto userinfoDto) {
        this.userinfoDto = userinfoDto;
    }
}