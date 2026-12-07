package sn.unchk.springbootapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.springbootapp.Entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long>
{
}

