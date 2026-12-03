package br.edu.exemplo.seguranca.service;

import br.edu.exemplo.seguranca.model.ForcaSenha;

import org.springframework.stereotype.Service;

@Service
public class PasswordService {

    private static final int TAMANHO_MINIMO = 8;

    public ForcaSenha avaliarForca(String senha) {
        if (senha.length() < TAMANHO_MINIMO) {
            return ForcaSenha.FRACA;
        }

        boolean temMaiuscula = false;
        boolean temMinuscula = false;
        boolean temDigito = false;
        boolean temEspecial = false;

        for (int i = 0; i < senha.length(); i++) {
            char caractere = senha.charAt(i);

            if (Character.isUpperCase(caractere)) {
                temMaiuscula = true;
            } else if (Character.isLowerCase(caractere)) {
                temMinuscula = true;
            } else if (Character.isDigit(caractere)) {
                temDigito = true;
            } else {
                temEspecial = true;
            }
        }

        int criteriosAtendidos = 0;
        if (temMaiuscula) {
            criteriosAtendidos++;
        }
        if (temMinuscula) {
            criteriosAtendidos++;
        }
        if (temDigito) {
            criteriosAtendidos++;
        }
        if (temEspecial) {
            criteriosAtendidos++;
        }

        if (criteriosAtendidos >= 3) {
            return ForcaSenha.FORTE;
        }
        if (criteriosAtendidos == 2) {
            return ForcaSenha.MEDIA;
        }
        return ForcaSenha.FRACA;
    }
}
