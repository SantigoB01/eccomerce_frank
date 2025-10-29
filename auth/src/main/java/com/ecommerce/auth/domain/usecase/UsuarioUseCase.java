package com.ecommerce.auth.domain.usecase;

import com.ecommerce.auth.domain.model.Usuario;
import com.ecommerce.auth.domain.model.gateway.EncrypterGateway;
import com.ecommerce.auth.domain.model.gateway.UsuarioGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UsuarioUseCase {
    private final UsuarioGateway usuarioGateway;
    private final EncrypterGateway encrypterGateway;

    public Usuario guardarUsuario (Usuario usuario) {
        if(usuario.getNombres() == null && usuario.getPassword() == null){
            throw new IllegalArgumentException("El nombre y la contraseña son obligatorios");
        }
        if (usuario.getEdad()<18) {
            System.out.println("Ojo con eso manito!!");
        }
        String passwordEncrypt = encrypterGateway.encrypt(usuario.getPassword());
        usuario.setPassword(passwordEncrypt);
        return usuarioGateway.guardarUsuario(usuario);
    }

    public void eliminarUsuarioPorId(Long id) {
        try{
            usuarioGateway.eliminarUsuario(id);
        } catch (Exception error){
            System.out.println(error.getMessage());
        }
    }

    public Usuario buscarUsuarioPorId (Long id) {
        try{
            return usuarioGateway.buscarPorId(id);
        }catch (Exception e){
            System.out.println(e.getMessage());
            return new Usuario();
        }
    }

    public Usuario actualizarUsuario (Usuario usuario){
        if (usuario.getId() == null){
            throw new IllegalArgumentException("El ID es obligatorio");
        }
        //if (usu)
        String passwordEncrypt = encrypterGateway.encrypt(usuario.getPassword());
        usuario.setPassword(passwordEncrypt);

        return usuarioGateway.actualizarUsuario(usuario);
    }

    public String loginConEmail(String email, String password) {
        String PassBD = usuarioGateway.loginConEmail(email, password);
        Boolean validacion = encrypterGateway.checkPass(password, PassBD);
        if(validacion) {
            return "Ha iniciado sesión con exito";
        }else{
            return "Contraseña o Correo incorrecto";
        }

    }
}
