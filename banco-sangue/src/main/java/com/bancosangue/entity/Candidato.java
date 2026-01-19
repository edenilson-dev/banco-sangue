
package com.bancosangue.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "candidato")
@Getter @Setter
public class Candidato {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String nome;
 private String cpf;
 private String rg;
 private String sexo;
 private String mae;
 private String pai;
 private String email;
 private String estado;
 private String cidade;
 private String bairro;
 private String endereco;
 private String cep;
 private String telefone;

 private Double altura;
 private Double peso;

 @Column(name = "tipo_sanguineo")
 private String tipoSanguineo;

 @Column(name = "data_nasc")
 private String dataNascimento;

 private Integer idade;

 public double getImc() {
  if (altura == null || peso == null) return 0;
  return peso / (altura * altura);
 }

 public boolean podeDoar() {
  return idade != null && idade >= 16 && idade <= 69 && peso != null && peso > 50;
 }

 public boolean isObeso() {
  return getImc() > 30;
 }
}