package com.example.Biblioteca_ABC.controller;
import com.example.Biblioteca_ABC.model.Autor;
import com.example.Biblioteca_ABC.service.AutorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.util.List;

@RestController
@RequestMapping("/api/biblioteca-abc/autor")
@RequiredArgsConstructor

public class AutorController {

        private final AutorService autorService;

        @GetMapping("/findAll")
        public ResponseEntity<List<Autor>> findAll(){
                try{
                        var result = autorService.findAll();

                        if (result.isEmpty()){
                                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
                        }
                        return new ResponseEntity<>(result, HttpStatus.OK);
                } catch (Exception e) {
                        return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
                }
        }

        @GetMapping("/findById/{id}")
        public ResponseEntity<Autor> findById(@PathVariable Integer id){
                try {
                        var result = autorService.findById(id);

                        if(result == null){
                                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
                        }

                        return new ResponseEntity<>(result, HttpStatus.OK);
                } catch (Exception e) {
                        return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
                }
        }

        @PostMapping("/save")
        public ResponseEntity<Autor> save(@RequestBody Autor autor){
                try {
                        var result = autorService.save(autor);
                        return new ResponseEntity<>(result, HttpStatus.OK);
                } catch (Exception e) {
                        return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
                }
        }

        @PutMapping("/update/{id}")
        public ResponseEntity<Autor> update(@RequestBody Autor autor,
                                            @PathVariable Integer id){
                try {
                        var result = autorService.update(autor, id);
                        return new ResponseEntity<>(result, HttpStatus.OK);
                } catch (Exception e) {
                        return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
                }
        }

        @DeleteMapping("/delete/{id}")
        public ResponseEntity<?> delete(@PathVariable Integer id){
                try {
                        var result = autorService.delete(id);
                        if(!result){
                                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
                        }
                        return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);

                } catch (Exception e){
                        return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
                }
        }

}
