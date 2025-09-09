package co.edu.unicauca.asae.time_slot_rest.controllers;

import co.edu.unicauca.asae.time_slot_rest.exception.ResourceNotFoundException;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.TimeSlotDTO;
import co.edu.unicauca.asae.time_slot_rest.facade.dto.TimeSlotResponseDTO;
import co.edu.unicauca.asae.time_slot_rest.facade.services.interfaces.ITimeSlotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/timeslots")
@RequiredArgsConstructor
public class TimeSlotController {
    
    private final ITimeSlotService timeSlotService;
    
    @Operation(summary = "Get all time slots", description = "Retrieve a list of all time slots")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list of time slots"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public ResponseEntity<List<TimeSlotDTO>> findAll() {
        return ResponseEntity.ok(timeSlotService.findAll());
    }
    
    @Operation(summary = "Get time slot by ID", description = "Retrieve a specific time slot by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved time slot"),
            @ApiResponse(responseCode = "404", description = "Time slot not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TimeSlotDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(timeSlotService.findById(id));
    }
    
    @Operation(summary = "Create a new time slot", description = "Create a new time slot with the provided data")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Time slot created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping
    public ResponseEntity<TimeSlotResponseDTO> create(@Valid @RequestBody TimeSlotDTO timeSlotDTO) {
        TimeSlotDTO savedTimeSlot = timeSlotService.save(timeSlotDTO);
        TimeSlotResponseDTO response = TimeSlotResponseDTO.success("Time slot created successfully", savedTimeSlot);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @Operation(summary = "Update time slot", description = "Update an existing time slot with the provided data")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Time slot updated successfully"),
            @ApiResponse(responseCode = "404", description = "Time slot not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PutMapping("/{id}")
    public ResponseEntity<TimeSlotResponseDTO> update(@PathVariable Long id, @Valid @RequestBody TimeSlotDTO timeSlotDTO) {
        TimeSlotDTO updatedTimeSlot = timeSlotService.update(id, timeSlotDTO);
        TimeSlotResponseDTO response = TimeSlotResponseDTO.success("Time slot updated successfully", updatedTimeSlot);
        return ResponseEntity.ok(response);
    }
    
    @Operation(summary = "Delete time slot", description = "Delete a time slot by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Time slot deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Time slot not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @DeleteMapping
    public ResponseEntity<Map<String, Object>> delete(@RequestParam Long id) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            timeSlotService.deleteById(id);
            
            response.put("success", true);
            response.put("message", "Time slot deleted successfully");
            response.put("id", id);
            return ResponseEntity.ok(response);
            
        } catch (ResourceNotFoundException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to delete time slot");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}