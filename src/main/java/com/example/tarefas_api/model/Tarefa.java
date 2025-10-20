package com.example.tarefas_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity @Table(name="tarefas")
public class Tarefa {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank @Size(max=120)
  private String nome;

  @NotNull
  private LocalDate dataEntrega;

  @NotBlank @Size(max=80)
  private String responsavel;

  public Long getId() { return id; }
  public String getNome() { return nome; }
  public void setNome(String nome) { this.nome = nome; }
  public LocalDate getDataEntrega() { return dataEntrega; }
  public void setDataEntrega(LocalDate dataEntrega) { this.dataEntrega = dataEntrega; }
  public String getResponsavel() { return responsavel; }
  public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
}
