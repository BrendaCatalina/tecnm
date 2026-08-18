package mx.tecnm.his;

public class Paciente {

    private String id;
    private String name;
    private String documentId;
    private String status;
    private int age;
    private String lastVisit;

    // Constructor vacío
    public Paciente() {
    }

    // Constructor con todos los datos
    public Paciente(String id, String name, String documentId,
                    String status, int age, String lastVisit) {

        this.id = id;
        this.name = name;
        this.documentId = documentId;
        this.status = status;
        this.age = age;
        this.lastVisit = lastVisit;
    }

    // Getter y Setter de id
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // Getter y Setter de name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter y Setter de documentId
    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    // Getter y Setter de status
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Getter y Setter de age
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Getter y Setter de lastVisit
    public String getLastVisit() {
        return lastVisit;
    }

    public void setLastVisit(String lastVisit) {
        this.lastVisit = lastVisit;
    }
}