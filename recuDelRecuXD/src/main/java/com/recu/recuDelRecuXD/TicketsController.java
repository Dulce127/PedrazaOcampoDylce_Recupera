package com.recu.recuDelRecuXD;

import com.recu.recuDelRecuXD.Entity.DTO.TicketDTO;
import com.recu.recuDelRecuXD.Entity.DTO.UusarioDTO;
import com.recu.recuDelRecuXD.Entity.TicketEntity;
import com.recu.recuDelRecuXD.Entity.UsuarioEntity;
import com.recu.recuDelRecuXD.Service.SistemaTickets;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/Tickets/")
@CrossOrigin({"*"})
public class TicketsController {

    @Autowired
    private SistemaTickets service;

    @GetMapping("/ticket")
    public TicketEntity ticket(@RequestBody TicketDTO dto) {
        return service.cambioEstadoTicket(dto.getTicketId());
    }

    @GetMapping("/usuario")
    public UsuarioEntity prioridad(@RequestBody TicketDTO dto){
        return service.CambioPrioridad(dto.getTicketId(), dto.getPrioridad()){
            return service
        }
    }

}
