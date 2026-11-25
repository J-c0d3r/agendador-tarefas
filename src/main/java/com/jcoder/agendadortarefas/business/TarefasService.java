package com.jcoder.agendadortarefas.business;

import com.jcoder.agendadortarefas.business.dto.TarefasDTO;
import com.jcoder.agendadortarefas.business.mapper.TaskUpdateConverter;
import com.jcoder.agendadortarefas.business.mapper.TasksConverter;
import com.jcoder.agendadortarefas.infrastructure.entity.TarefasEntity;
import com.jcoder.agendadortarefas.infrastructure.enums.StatusNotificationEnum;
import com.jcoder.agendadortarefas.infrastructure.exceptions.ResourceNotFoundException;
import com.jcoder.agendadortarefas.infrastructure.repository.TarefasRepository;
import com.jcoder.agendadortarefas.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {

    private final TarefasRepository tarefasRepository;
    private final TasksConverter tasksConverter;
    private final JwtUtil jwtUtil;
    private final TaskUpdateConverter taskUpdateConverter;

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


    public void deleteTaskById(String id) {
        try {
            tarefasRepository.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException("Erro ao deletar tarefa por id, id inexistente " + id, e.getCause());
        }
    }

    public TarefasDTO changeStatus(StatusNotificationEnum status, String id) {
        try {
            TarefasEntity entity = tarefasRepository.findById(id).
                    orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada " + id));
            entity.setStatusNotificationEnum(status);
            return tasksConverter.toTaskDTO(tarefasRepository.save(entity));
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException("Erro ao alterar status da tarefa " + e.getCause());
        }
    }

    public TarefasDTO updateTarefas(TarefasDTO dto, String id) {
        try {
            TarefasEntity entity = tarefasRepository.findById(id).
                    orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada " + id));
            taskUpdateConverter.updateTarefas(dto, entity);
            return tasksConverter.toTaskDTO(tarefasRepository.save(entity));
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException("Erro ao alterar status da tarefa " + e.getCause());
        }
    }

}








