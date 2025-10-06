package com.arabsoft.formation.projection;

import java.time.LocalDate;

public interface AssujettiProjection {
    Long getId();
    String getNom();
    String getPrenom();
    String getCin();
    LocalDate getDateNaissance();
    String getLieuNaissance();
    String getAdresse();
    String getEmail();
    String getTelephone();
}