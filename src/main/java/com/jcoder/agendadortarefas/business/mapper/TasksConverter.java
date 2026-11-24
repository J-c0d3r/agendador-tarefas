package com.jcoder.agendadortarefas.business.mapper;

import com.jcoder.agendadortarefas.business.dto.TarefasDTO;
import com.jcoder.agendadortarefas.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TasksConverter {

    TarefasEntity toTaskEntity(TarefasDTO dto);

    TarefasDTO toTaskDTO(TarefasEntity entity);

}
