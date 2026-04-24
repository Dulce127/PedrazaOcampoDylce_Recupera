package com.recu.recuDelRecuXD.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table (name = "Ticket")
public class TicketEntity {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)

    private Long id;
    private String descripcion;
    private String estado;
    private String prioridad;

    @ManyToOne
    @JoinColumn ( name = "usuario_id")
    private UsuarioEntity usuario;
}
