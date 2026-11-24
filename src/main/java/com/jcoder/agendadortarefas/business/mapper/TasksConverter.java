package com.jcoder.agendadortarefas.business.mapper;

import com.jcoder.agendadortarefas.business.dto.TarefasDTO;
import com.jcoder.agendadortarefas.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TasksConverter {

    //    @Mapping(source = "id", target = "id")
    //    @Mapping(source = "dataEvento", target = "dataEvento")
    //    @Mapping(source = "dataCriacao", target = "dataCriacao")
    TarefasEntity toTaskEntity(TarefasDTO dto);

    TarefasDTO toTaskDTO(TarefasEntity entity);

    List<TarefasEntity> toListTasksEntity(List<TarefasDTO> dtos);

    List<TarefasDTO> toListTasksDTO(List<TarefasEntity> entities);

}
