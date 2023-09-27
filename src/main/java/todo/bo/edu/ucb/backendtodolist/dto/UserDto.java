package todo.bo.edu.ucb.backendtodolist.dto;

import java.io.Serial;

public class UserDto {
    private String name;
    private String gmail;
    public UserDto(String name, String gmail) {
        this.name = name;
        this.gmail = gmail;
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

    @Override
    public String toString() {
        return "UserDto{" +
                "name='" + name + '\'' +
                ", gmail='" + gmail + '\'' +
                '}';
    }
}
