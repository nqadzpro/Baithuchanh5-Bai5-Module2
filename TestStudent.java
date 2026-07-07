class Student {
    private String name = "John";
    private String classes = "C02";
    public Student() {
};
    public void setName(String name) {
        this.name = name;
    }
    public void setClasses(String classes) {
        this.classes = classes; 
    }
}
public class TestStudent {
    public static void main(String[] args) {
        Student st = new Student();
        st.setName("Nam");
        st.setClasses("A03");
    }
}