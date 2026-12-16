package dev.matheusIf.mastersys.service;

import dev.matheusIf.mastersys.repository.AlunoRepository;

public class AlunoService {

    public final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository){
        this.alunoRepository = alunoRepository;
    }

}
