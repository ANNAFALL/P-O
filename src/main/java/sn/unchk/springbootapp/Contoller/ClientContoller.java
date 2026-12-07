package sn.unchk.springbootapp.Contoller;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import sn.unchk.springbootapp.DTO.CreateClientDTO;
import sn.unchk.springbootapp.Entity.Client;
import sn.unchk.springbootapp.Services.ClientService;

@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor

public class ClientContoller {

    private final ClientService clientService;

    @PostMapping
    public Client createClient(@RequestBody @Validated CreateClientDTO ClientDTO ){
        return clientService.addClient(ClientDTO);
    }

}
