package tn.esprit.autolocfin.Service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocfin.Entities.Client;
import tn.esprit.autolocfin.repositories.ClientRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ClientServiceImpl clientService;

    @Test
    void ajouterClient_enregistreEtRetourneLeClient() {
        Client client = mock(Client.class);
        Client sauvegarde = mock(Client.class);
        when(clientRepository.save(client)).thenReturn(sauvegarde);

        assertSame(sauvegarde, clientService.ajouterClient(client));
        verify(clientRepository).save(client);
    }

    @Test
    void supprimerClient_transmetLeBonIdentifiant() {
        clientService.supprimerClient(42L);

        verify(clientRepository).deleteById(42L);
    }

    @Test
    void modifierClient_enregistreEtRetourneLeClient() {
        Client client = mock(Client.class);
        Client sauvegarde = mock(Client.class);
        when(clientRepository.save(client)).thenReturn(sauvegarde);

        assertSame(sauvegarde, clientService.modifierClient(client));
        verify(clientRepository).save(client);
    }

    @Test
    void afficherListe_retourneLaListeDuRepository() {
        List<Client> clients = List.of(mock(Client.class));
        when(clientRepository.findAll()).thenReturn(clients);

        assertSame(clients, clientService.afficherListe());
        verify(clientRepository).findAll();
    }

    @Test
    void clientparId_retourneLeClientTrouve() {
        Client client = mock(Client.class);
        when(clientRepository.findById(42L)).thenReturn(Optional.of(client));

        assertSame(client, clientService.ClientparId(42L));
        verify(clientRepository).findById(42L);
    }

    @Test
    void clientparId_retourneNullQuandLeClientEstAbsent() {
        when(clientRepository.findById(42L)).thenReturn(Optional.empty());

        assertNull(clientService.ClientparId(42L));
    }

    @Test
    void ajouterListe_enregistreEtRetourneLaListe() {
        List<Client> clients = List.of(mock(Client.class));
        List<Client> sauvegardes = List.of(mock(Client.class));
        when(clientRepository.saveAll(clients)).thenReturn(sauvegardes);

        assertSame(sauvegardes, clientService.ajouterListe(clients));
        verify(clientRepository).saveAll(clients);
    }
}
