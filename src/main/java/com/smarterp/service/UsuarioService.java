package com.smarterp.service;

import com.smarterp.dto.UsuarioCreateDTO;
import com.smarterp.dto.UsuarioDTO;

import java.util.List;

public interface UsuarioService {
    List<UsuarioDTO> listarTodos();
    UsuarioDTO criar(UsuarioCreateDTO dto);
    UsuarioDTO atualizar(Long id, UsuarioCreateDTO dto);
    void deletar(Long id);
}
