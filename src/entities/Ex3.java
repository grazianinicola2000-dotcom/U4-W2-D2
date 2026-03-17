package entities;

import java.util.Objects;

public class Ex3 {
    private String name;
    private String telNum;

    public Ex3(String name, String telNum) {
        this.name = name;
        this.telNum = telNum;
    }

    public String getName() {
        return name;
    }

    public String getTelNum() {
        return telNum;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Ex3 ex3 = (Ex3) o;
        return Objects.equals(name, ex3.name) && Objects.equals(telNum, ex3.telNum);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, telNum);
    }

    @Override
    public String toString() {
        return "Ex3{" +
                "name='" + name + '\'' +
                ", telNum='" + telNum + '\'' +
                '}';
    }
}
