package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.utils;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Address;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Technician;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Ticket;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.User;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.AdrressRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.TechnicianRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.TicketRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.UserRepository;
import jakarta.transaction.Transactional;

@Component
public class InitializeSupportDatabase {

    @Autowired
    private TechnicianRepository technicianRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AdrressRepository addressRepository;

    @EventListener(ApplicationReadyEvent.class) // Executa quando a aplicação estiver pronta
    @Transactional // Tudo em uma transação
    public void run() {
        if (technicianRepository.count() > 0) {
            return;
        }

        Address aCarlos = new Address();
        aCarlos.setPlace("Rua dos Técnicos");
        aCarlos.setNumber("100");
        aCarlos.setZipCode("140000");
        addressRepository.save(aCarlos);

        Address aMariana = new Address();
        aMariana.setPlace("Avenida das Técnicas");
        aMariana.setNumber("200");
        aMariana.setZipCode("141000");
        addressRepository.save(aMariana);

        addressRepository.flush();

        Technician carlos = new Technician();
        carlos.setName("Carlos Roberto");
        carlos.setEmail("carlos@suporte.com");
        carlos.setSpecialty("Redes e Servidores");
        carlos.setGender("M");
        carlos.setPhone("11999999999");
        carlos.setAddress(aCarlos);
        technicianRepository.save(carlos);

        Technician mariana = new Technician();
        mariana.setName("Mariana Souza");
        mariana.setEmail("mariana@suporte.com");
        mariana.setSpecialty("Sistemas e Banco de Dados");
        mariana.setGender("F");
        mariana.setPhone("11988888888");
        mariana.setAddress(aMariana);
        technicianRepository.save(mariana);

        technicianRepository.flush();

        List<User> users = userRepository.findAll();
        User user1 = users.isEmpty() ? null : users.get(0);
        User user2 = users.size() > 1 ? users.get(1) : user1;

        if (user1 != null) {
            Ticket t1 = new Ticket();
            t1.setTitle("Servidor fora do ar");
            t1.setDescription("O servidor de arquivos parou de responder às solicitações na rede local.");
            t1.setStatus("Em Atendimento");
            t1.setUrgency("Alta");
            t1.setTechnician(carlos);
            t1.setUser(user1);
            ticketRepository.save(t1);

            Ticket t2 = new Ticket();
            t2.setTitle("Erro ao acessar o banco");
            t2.setDescription("Sistemas web apresentando erro de conexão com o banco de dados principal.");
            t2.setStatus("Aberto");
            t2.setUrgency("Alta");
            t2.setTechnician(mariana);
            t2.setUser(user2);
            ticketRepository.save(t2);

            Ticket t3 = new Ticket();
            t3.setTitle("Mouse quebrado");
            t3.setDescription("Solicitação de substituição do mouse do setor administrativo.");
            t3.setStatus("Resolvido");
            t3.setUrgency("Baixa");
            t3.setTechnician(carlos);
            t3.setUser(user1);
            ticketRepository.save(t3);
        }
    }
}
