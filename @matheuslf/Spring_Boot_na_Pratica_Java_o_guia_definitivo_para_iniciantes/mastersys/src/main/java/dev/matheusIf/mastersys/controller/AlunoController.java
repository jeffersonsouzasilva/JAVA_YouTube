package dev.matheusIf.mastersys.controller;

import dev.matheusIf.mastersys.dto.AlunoRequest;
import dev.matheusIf.mastersys.dto.AlunoResponse;
import dev.matheusIf.mastersys.service.AlunoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
    private  final AlunoService alunoService;

    public AlunoController(AlunoService alunoService){
        this.alunoService = alunoService;
    }

    @PostMapping
    public AlunoResponse cadastrar(@RequestBody AlunoRequest alunoRequest){
        return alunoService.cadastrar(alunoRequest);
    }
}
