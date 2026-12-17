package com.mateomv66.imdb.service;

import com.mateomv66.imdb.dto.ActorDetail;
import com.mateomv66.imdb.dto.RoleSummary;
import com.mateomv66.imdb.model.Actor;
import com.mateomv66.imdb.model.Role;
import com.mateomv66.imdb.repository.ActorRepository;
import com.mateomv66.imdb.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ActorServiceImpl implements ActorService {

    private final ActorRepository actorRepository;
    private final RoleRepository roleRepository;

    public ActorServiceImpl(ActorRepository actorRepository, RoleRepository roleRepository) {
        this.actorRepository = actorRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public ActorDetail buscarPorId(Integer id) {
        Optional<Actor> actor = actorRepository.findById(id);
        if (actor.isEmpty()) {
            throw new NoEncontradoException("No existe el actor " + id);
        }
        List<RoleSummary> filmography = new ArrayList<>();
        for (Role role : roleRepository.findFilmographyByActor(id)) {
            filmography.add(new RoleSummary(role.getMovie().getId(), role.getMovie().getName(),
                    role.getMovie().getYear(), role.getCharacterName()));
        }
        return new ActorDetail(actor.get().getId(),
                actor.get().getFirstName() + " " + actor.get().getLastName(), filmography);
    }
}
