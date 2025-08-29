package com.smarterp.service;

import com.smarterp.dto.UsuarioCreateDTO;
import com.smarterp.dto.UsuarioDTO;
import com.smarterp.exception.EmailJaCadastradoException;
import com.smarterp.exception.UsuarioNotFoundException;
import com.smarterp.model.Usuario;
import com.smarterp.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService, UserDetailsService {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepo, PasswordEncoder passwordEncoder) {
        this.usuarioRepo = usuarioRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<UsuarioDTO> listarTodos() {
        return usuarioRepo.findAll()
                .stream()
                .map(UsuarioDTO::new)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public UsuarioDTO criar(UsuarioCreateDTO dto) {
        if (usuarioRepo.existsByEmail(dto.getEmail())) {
            throw new EmailJaCadastradoException(dto.getEmail());
        }
        Usuario u = new Usuario();
        u.setNome(dto.getNome());
        u.setEmail(dto.getEmail());
        u.setSenha(passwordEncoder.encode(dto.getSenha()));
        u.setRoles(dto.getRoles() == null || dto.getRoles().isEmpty()
                ? new HashSet<>(List.of("ROLE_USER"))
                : new HashSet<>(dto.getRoles()));
        u = usuarioRepo.save(u);
        return new UsuarioDTO(u);
    }

    @Override
    @Transactional
    public UsuarioDTO atualizar(Long id, UsuarioCreateDTO dto) {
        Usuario u = usuarioRepo.findById(id)
                .orElseThrow(UsuarioNotFoundException::new);

        if (!u.getEmail().equals(dto.getEmail()) && usuarioRepo.existsByEmail(dto.getEmail())) {
            throw new EmailJaCadastradoException(dto.getEmail());
        }

        u.setNome(dto.getNome());
        u.setEmail(dto.getEmail());

        if (dto.getSenha() != null && !dto.getSenha().isBlank()) {
            u.setSenha(passwordEncoder.encode(dto.getSenha()));
        }

        if (dto.getRoles() != null && !dto.getRoles().isEmpty()) {
            u.setRoles(new HashSet<>(dto.getRoles()));
        }

        return new UsuarioDTO(usuarioRepo.save(u));
    }

    @Override
    @Transactional
    public void deletar(Long id) {
        if (!usuarioRepo.existsById(id)) {
            throw new UsuarioNotFoundException();
        }
        usuarioRepo.deleteById(id);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return usuarioRepo.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
    }
}
