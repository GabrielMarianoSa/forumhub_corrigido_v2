package br.com.forumhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.forumhub.model.Topico;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
}
