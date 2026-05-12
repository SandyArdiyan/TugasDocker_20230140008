package com.tugas.deploy.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@Table(name = "20230140008_users")
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    private String Id;
    private String nim;
    private String nama;
    private String jenisKelamin;
}