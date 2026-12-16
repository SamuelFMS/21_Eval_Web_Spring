package fr.fms.distopia.services;

import fr.fms.distopia.dao.ClientRepository;
import fr.fms.distopia.entities.Client;
import fr.fms.distopia.entities.Role;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private final ClientRepository clientRepository;

    public String encodePassword(String password) {
        return encoder.encode(password);
    }

    public boolean verifyLogin(String username, String password, HttpSession session) {
        Client clientToVerify = clientRepository.findByUser(username);
        if(clientToVerify == null) {
            return false;
        }
        if(encoder.matches(password, clientToVerify.getHashedpassword())) {
            session.setAttribute("clientUsername", clientToVerify.getUser());
            if(clientToVerify.getRole() == null) {
                session.setAttribute("clientRole", null);
            } else {
                session.setAttribute("clientRole", clientToVerify.getRole().getRole());
            }
            return true;
        }
        else {
            return false;
        }
    }

    public Client findByUser(String username) {
        return clientRepository.findByUser(username);
    }

    public Client tryCreateUser(String username, String password, Role role) {
        if(clientRepository.existsByUser(username)) {
            return null;
        }
        String hashedPassword = encodePassword(password);
        Client newClient= new Client(null, username, hashedPassword, role);
        clientRepository.save(newClient);
        return newClient;
    }
    public Client tryCreateUser(String username, String password) {
        return tryCreateUser(username, password, null);
    }

    public void logout(HttpSession session) {
        session.removeAttribute("clientUsername");
        session.removeAttribute("clientRole");
    }
}
