package com.cinema.Modele;

import java.util.Date;

public class Notification {
    private String id;
    private String titre;
    private String message;
    private String type;
    private Date dateCreation;
    private boolean lue;
    private String destinataireId;
    private Date dateLecture;

    public Notification(String id, String titre, String message, String type,
                        Date dateCreation, boolean lue, String destinataireId, Date dateLecture) {
        this.id = id;
        this.titre = titre;
        this.message = message;
        this.type = type;
        this.dateCreation = dateCreation;
        this.lue = lue;
        this.destinataireId = destinataireId;
        this.dateLecture = dateLecture;
    }

    // Getters
    public String getId() { return id; }
    public String getTitre() { return titre; }
    public String getMessage() { return message; }
    public String getType() { return type; }
    public Date getDateCreation() { return dateCreation; }
    public boolean isLue() { return lue; }
    public String getDestinataireId() { return destinataireId; }
    public Date getDateLecture() { return dateLecture; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setMessage(String message) { this.message = message; }
    public void setType(String type) { this.type = type; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }
    public void setLue(boolean lue) {
        this.lue = lue;
        if (lue && this.dateLecture == null) {
            this.dateLecture = new Date();
        }
    }
    public void setDestinataireId(String destinataireId) { this.destinataireId = destinataireId; }
    public void setDateLecture(Date dateLecture) { this.dateLecture = dateLecture; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s",
                lue ? "LU" : "NON LU",
                titre,
                dateCreation != null ?
                        new java.text.SimpleDateFormat("dd/MM HH:mm").format(dateCreation) :
                        "N/A");
    }
}