package todo.bo.edu.ucb.backendtodolist.dto;

import java.security.Timestamp;
import java.util.Date;

public class TaskDto {
    Timestamp creation_date;
    Date finish_date;
    Timestamp execution_date;
    String title;
    String description;
    Boolean state;
    UserDto userDto;
    LabelDto labelDto;

    public TaskDto(Timestamp creation_date, Date finish_date, Timestamp execution_date, String title, String description, Boolean state, UserDto userDto, LabelDto labelDto) {
        this.creation_date = creation_date;
        this.finish_date = finish_date;
        this.execution_date = execution_date;
        this.title = title;
        this.description = description;
        this.state = state;
        this.userDto = userDto;
        this.labelDto = labelDto;
    }

    public Timestamp getCreation_date() { return creation_date; }

    public void setCreation_date(Timestamp creation_date) { this.creation_date = creation_date; }

    public Date getFinish_date() { return finish_date; }

    public void setFinish_date(Date finish_date) { this.finish_date = finish_date; }

    public Timestamp getExecution_date() { return execution_date; }

    public void setExecution_date(Timestamp execution_date) { this.execution_date = execution_date; }

    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public Boolean getState() { return state; }

    public void setState(Boolean state) { this.state = state; }

    public UserDto getUserDto() { return userDto; }

    public void setUserDto(UserDto userDto) { this.userDto = userDto; }

    public LabelDto getLabelDto() { return labelDto; }

    public void setLabelDto(LabelDto labelDto) { this.labelDto = labelDto; }

    @Override
    public String toString() {
        return "TaskDto{" +
                "creation_date=" + creation_date +
                ", finish_date=" + finish_date +
                ", execution_date=" + execution_date +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", state=" + state +
                ", userDto=" + userDto +
                ", labelDto=" + labelDto +
                '}';
    }
}
