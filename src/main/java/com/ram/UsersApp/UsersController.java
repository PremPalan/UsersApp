package com.ram.UsersApp;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List; // Added missing import
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/users")
public class UsersController {

    private SimpleRepository userRepository;

    @GetMapping
    public ResponseEntity<Iterable<User>> getAll() { // Fixed missing generic diamond brackets
        return ResponseEntity.ok(this.userRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> findUserById(@PathVariable Integer id) { // Fixed missing generic diamond brackets
        return ResponseEntity.of(this.userRepository.findById(id));
    }

    @RequestMapping(method = {RequestMethod.POST, RequestMethod.PUT})
    public ResponseEntity<User> save(@RequestBody @Valid User user) { // Fixed missing generic diamond brackets
        User result = (User) this.userRepository.save(user);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                // Assuming result.id() exists (e.g. if User is a Java Record),
                // passing result ensures buildAndExpand can resolve the template property.
                .buildAndExpand(result)
                .toUri();
        return ResponseEntity.created(location).body((User) this.userRepository.findById(result.id()).get());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        this.userRepository.deleteById(id);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) { // Added missing generic types
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        errors.put("time", LocalDateTime.now().format(java.time.format.DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        return errors;
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) { // Added missing generic types
        Map<String, Object> errors = new HashMap<>(); // Added missing generic types (Object because code is Integer and message/time are Strings)
        errors.put("code", HttpStatus.BAD_REQUEST.value());
        errors.put("message", ex.getMessage());
        errors.put("time", LocalDateTime.now().format(java.time.format.DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        return errors;
    }
}