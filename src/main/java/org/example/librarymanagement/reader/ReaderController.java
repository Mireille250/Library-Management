package org.example.librarymanagement.reader;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/Reader")
public class ReaderController {

    private final ReaderService readerService;

    @Autowired
    public ReaderController(ReaderService readerService) {

        this.readerService = readerService;
    }

    @PostMapping("/addReader")
    public ResponseEntity<String> addReader(@RequestBody ReaderRequestDTO readerDTO) {
        Reader reader = new Reader();
        reader.setName(readerDTO.getName());
        reader.setEmail(readerDTO.getEmail());
        reader.setPhone_number(readerDTO.getPhone_number());

        readerService.addReader(reader);

        return ResponseEntity.ok("Reader was added successfully");
    }

    private ReaderResponseDTO mapToResponseDTO(Reader reader) {
        ReaderResponseDTO dto = new ReaderResponseDTO();
        dto.setName(reader.getName());
        dto.setEmail(reader.getEmail());
        return dto;
    }

    @GetMapping("/{readerName}")
    @Operation(summary = "getting the reader using their name")
    public ResponseEntity<ReaderResponseDTO> getReaderByName(@PathVariable String readerName) {
        Reader reader = readerService.getReaderName(readerName);
        ReaderResponseDTO response = mapToResponseDTO(reader);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "getting all readers that are saved")
    public ResponseEntity<List<ReaderResponseDTO>> getAllReaders() {
        List<Reader> readers = readerService.getAllReaders();
        List<ReaderResponseDTO> dtoList = readers.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtoList);
    }
    @DeleteMapping("/{id}")
    @Operation(summary = " deleting readers by their id")
    public ResponseEntity<Void> deleteReader(@PathVariable Long id, java.io.Reader reader) {
        readerService.deleteReader(id);
        return ResponseEntity.noContent().build();
    }
}