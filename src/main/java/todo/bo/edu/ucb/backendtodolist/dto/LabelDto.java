package todo.bo.edu.ucb.backendtodolist.dto;

public class LabelDto {
    String label_name;
    String label_color;

    public LabelDto(String label_name, String label_color) {
        this.label_name = label_name;
        this.label_color = label_color;
    }

    public String getLabel_name() { return label_name; }

    public void setLabel_name(String label_name) { this.label_name = label_name; }

    public String getLabel_color() { return label_color; }

    public void setLabel_color(String label_color) { this.label_color = label_color; }

    @Override
    public String toString() {
        return "LabelDto{" +
                "label_name='" + label_name + '\'' +
                ", label_color='" + label_color + '\'' +
                '}';
    }
}
