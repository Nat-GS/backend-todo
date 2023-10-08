package todo.bo.edu.ucb.backendtodolist.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "task")
public class TaskDto {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id_task;
    @ManyToOne
    @JoinColumn(name = "id_userinfo")
    private UserinfoDto userinfoDto;
    @ManyToOne
    @JoinColumn(name = "id_label")
    private LabelDto labelDto;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date creation_date;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date finish_date;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(nullable = true)
    private Date execution_date;
    private String title;
    private String description;
    private Boolean state;

    public TaskDto(Integer id_task, UserinfoDto userinfoDto, LabelDto labelDto, Date creation_date, Date finish_date, Date execution_date, String title, String description, Boolean state) {
        this.id_task = id_task;
        this.userinfoDto = userinfoDto;
        this.labelDto = labelDto;
        this.creation_date = creation_date;
        this.finish_date = finish_date;
        this.execution_date = execution_date;
        this.title = title;
        this.description = description;
        this.state = state;
    }

    public TaskDto() {

    }

    public Integer getId_task() {
        return id_task;
    }

    public UserinfoDto getUserinfoDto() {
        return userinfoDto;
    }

    public void setUserinfoDto(UserinfoDto userinfoDto) {
        this.userinfoDto = userinfoDto;
    }

    public LabelDto getLabelDto() {
        return labelDto;
    }

    public void setLabelDto(LabelDto labelDto) {
        this.labelDto = labelDto;
    }

    public Date getCreation_date() {
        return creation_date;
    }

    public void setCreation_date(Date creation_date) {
        this.creation_date = creation_date;
    }

    public Date getFinish_date() {
        return finish_date;
    }

    public void setFinish_date(Date finish_date) {
        this.finish_date = finish_date;
    }

    public Date getExecution_date() {
        return execution_date;
    }

    public void setExecution_date(Date execution_date) {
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
