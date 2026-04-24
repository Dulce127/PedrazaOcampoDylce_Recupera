package com.recu.recuDelRecuXD.Service;

import com.recu.recuDelRecuXD.Entity.DTO.UusarioDTO;
import com.recu.recuDelRecuXD.Entity.TicketEntity;
import com.recu.recuDelRecuXD.Entity.UsuarioEntity;
import com.recu.recuDelRecuXD.Repository.TicketRepository;
import com.recu.recuDelRecuXD.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class SistemaTickets {
    private TicketRepository ticketRepository;
    private UsuarioRepository usuarioRepository;

    public SistemaTickets(TicketRepository ticketRepository, UsuarioRepository usuarioRepository) {
        this.ticketRepository = ticketRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioEntity validaruUsuario(Long usuarioId, String descripcion, String prioridad){
        UsuarioEntity usuario = usuarioRepository.findById(usuarioId).get();

        TicketEntity ticket = new TicketEntity();
        ticket.setDescripcion(descripcion);

        if (!usuario.isActivo()) {
            throw new RuntimeException("Uusario inactivo");
        }
        if (ticket.getDescripcion() == null){
            throw new RuntimeException("Descripcion vacia");
        }

        ticket.setDescripcion("Abierto");
        ticket.setPrioridad(prioridad);
        ticket.setUsuario(usuario);

        return usuarioRepository.save(usuario);
    }

    public TicketEntity cambioEstadoTicket(Long ticketId){
        TicketEntity ticket = ticketRepository.findById(ticketId).get();

        if(ticket.getEstado().equals("CERRADO")){
            throw new RuntimeException("TICKET CERRADO, NO MODIFICABLE");
        }

        if(ticket.getPrioridad().equals("ABIERTO")){
            ticket.setEstado("EN PROCESO");

        } else if (ticket.getEstado().equals("EN PROCESO")) {
            ticket.setEstado("CERRADO");
        }
        return ticketRepository.save(ticket);
    }


    public TicketEntity CambioPrioridad(Long ticketId, String Prioridad){
        TicketEntity ticket = ticketRepository.findById(ticketId).get();


        if(ticket.getEstado().equals("CERRADO")){
            throw new RuntimeException("TICKET CERRADO");
        }


        ticket.setPrioridad(Prioridad);


        return ticketRepository.save(ticket);
    }

    public UsuarioEntity desactivar(Long usuarioId){
        UsuarioEntity usuario = usuarioRepository.findById(usuarioId).get();


        usuario.setActivo(false);


        return usuarioRepository.save(usuario);
    }






}
