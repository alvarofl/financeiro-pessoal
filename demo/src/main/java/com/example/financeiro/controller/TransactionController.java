

pakage com.example.demo.controller;


import java.util.List;

import main.java.com.example.financeiro.entity.dto.TransactionRequestDTO;



@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public  class TransactionController {
    private final TransactionService TransactionService;
@PostMapping
//esse postmapping servirá para criar uma novva transação 
    public  ResponceEntity<TransactionResponceDTO> create (
    @Valid @RequestBody TransactionRequestDTO dto) {
//o valid para validar os dados que estão sendo enviados
        TransactionResponseDTO response = transactionService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(transactionService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponseDTO>> findAll(
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer year) {

        return ResponseEntity.ok(transactionService.findAll(month, year));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        transactionService.delete(id);
        return ResponseEntity.noContent().build();

    
}