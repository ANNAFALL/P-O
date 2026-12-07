package sn.unchk.springbootapp.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.unchk.springbootapp.DTO.CreateClientDTO;
import sn.unchk.springbootapp.Entity.Client;
import sn.unchk.springbootapp.Repository.ClientRepository;

import java.util.List;

@Service
@RequiredArgsConstructor

public class ClientService {
    private final ClientRepository clientRepository;

    public Client addClient(CreateClientDTO clientDTO){
        Client client = new Client();
        client.setEmail(clientDTO.email());
        client.setFirstName(clientDTO.firstname());
        client.setLastName(clientDTO.lastname());
        return clientRepository.save(client);
    }

    public List<Client> listClients()
    {
        return clientRepository.findAll();
    }
}
