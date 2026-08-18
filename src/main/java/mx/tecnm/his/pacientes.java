package mx.tecnm.his;

public class pacientes {

    private String id;
    private String name;
    private String documentId;
    private String status;
    private int age;
    private String lastVisit;

    public pacientes() {
    }

    public pacientes(String id, String name, String documentId,
                    String status, int age, String lastVisit) {

        this.id = id;
        this.name = name;
        this.documentId = documentId;
        this.status = status;
        this.age = age;
        this.lastVisit = lastVisit;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getLastVisit() {
        return lastVisit;
    }

    public void setLastVisit(String lastVisit) {
        this.lastVisit = lastVisit;
    }
}