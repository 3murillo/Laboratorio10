package br.edu.ifgoias.academico.resources;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.edu.ifgoias.academico.dto.AlunoDTO;
import br.edu.ifgoias.academico.services.AlunoService;
import org.springframework.web.server.ResponseStatusException;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/alunos")
public class AlunoResource {

    @Autowired
    private AlunoService servico;

    @GetMapping
    @Operation(summary = "Lista alunos (paginado)")
    public ResponseEntity<Page<AlunoDTO>> listaAlunos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(servico.listaAluno(page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Procurar aluno por id")
    public ResponseEntity<AlunoDTO> procurarAluno(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(servico.procurarAlunoPorId(id));
        } catch (RuntimeException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }

    @PostMapping
    @Operation(summary = "Inserir novo aluno")
    public ResponseEntity<AlunoDTO> inserirAluno(@RequestBody AlunoDTO alunoDTO) {
        AlunoDTO criado = servico.inserirAluno(alunoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Alterar aluno por id")
    public ResponseEntity<AlunoDTO> alterarAluno(@PathVariable Integer id, @RequestBody AlunoDTO alunoDTO) {
        try {
            return ResponseEntity.ok(servico.alterarAluno(id, alunoDTO));
        } catch (RuntimeException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir aluno por id")
    public ResponseEntity<String> excluirAluno(@PathVariable Integer id) {
        try {
            servico.excluirAluno(id);
            return ResponseEntity.status(HttpStatus.OK).body("Aluno id:" + id + " excluído!");
        } catch (RuntimeException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }
}
