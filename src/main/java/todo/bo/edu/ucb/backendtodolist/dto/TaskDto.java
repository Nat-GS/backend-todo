package todo.bo.edu.ucb.backendtodolist.dto;

import jakarta.persistence.*;

import java.security.Timestamp;
import java.util.Date;

@Entity
@Table(name = "task")
public class TaskDto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id_task;
    @ManyToOne
    @JoinColumn(name = "id_userinfo")
    private UserinfoDto UserinfoDto;
    @jdk.jfr.Timestamp
    Timestamp creation_date;
    Date finish_date;
    @jdk.jfr.Timestamp
    Timestamp execution_date;
    String title;
    String description;
    Boolean state;

    public TaskDto(todo.bo.edu.ucb.backendtodolist.dto.UserinfoDto userinfoDto, Timestamp creation_date, Date finish_date, Timestamp execution_date, String title, String description, Boolean state) {
        UserinfoDto = userinfoDto;
        this.creation_date = creation_date;
        this.finish_date = finish_date;
        this.execution_date = execution_date;
        this.title = title;
        this.description = description;
        this.state = state;
    }

    public TaskDto() {}

    public todo.bo.edu.ucb.backendtodolist.dto.UserinfoDto getUserinfoDto() {
        return UserinfoDto;
    }

    public void setUserinfoDto(todo.bo.edu.ucb.backendtodolist.dto.UserinfoDto userinfoDto) {
        UserinfoDto = userinfoDto;
    }

    public Timestamp getCreation_date() {
        return creation_date;
    }

    public void setCreation_date(Timestamp creation_date) {
        this.creation_date = creation_date;
    }

    public Date getFinish_date() {
        return finish_date;
    }

    public void setFinish_date(Date finish_date) {
        this.finish_date = finish_date;
    }

    public Timestamp getExecution_date() {
        return execution_date;
    }

    public void setExecution_date(Timestamp execution_date) {
        this.execution_date = execution_date;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getState() {
        return state;
    }

    public void setState(Boolean state) {
        this.state = state;
    }
}
