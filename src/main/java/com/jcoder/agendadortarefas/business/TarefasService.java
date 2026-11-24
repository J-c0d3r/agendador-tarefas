package com.jcoder.agendadortarefas.business;

import com.jcoder.agendadortarefas.business.dto.TarefasDTO;
import com.jcoder.agendadortarefas.business.mapper.TasksConverter;
import com.jcoder.agendadortarefas.infrastructure.entity.TarefasEntity;
import com.jcoder.agendadortarefas.infrastructure.enums.StatusNotificationEnum;
import com.jcoder.agendadortarefas.infrastructure.repository.TarefasRepository;
import com.jcoder.agendadortarefas.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {

    private final TarefasRepository tarefasRepository;
    private final TasksConverter tasksConverter;
    private final JwtUtil jwtUtil;

    public TarefasDTO registerTask(String token, TarefasDTO dto) {

        String email = jwtUtil.extractEmailToken(token.substring(7));
        dto.setDataCriacao(LocalDateTime.now());
        dto.setStatusNotificationEnum(StatusNotificationEnum.PENDENTE);
        dto.setEmailUser(email);
        TarefasEntity entity = tasksConverter.toTaskEntity(dto);

        return tasksConverter.toTaskDTO(tarefasRepository.save(entity));
    }

    public List<TarefasDTO> buscaTarefasAgendadasPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal) {
        return tasksConverter.toListTasksDTO(
                tarefasRepository.findByDataEventoBetween(dataInicial, dataFinal));
    }

    public List<TarefasDTO> buscaTarefasPorEmail(String token) {
        String email = jwtUtil.extractEmailToken(token.substring(7));
        return tasksConverter.toListTasksDTO(tarefasRepository.findByEmailUser(email));
    }

}
