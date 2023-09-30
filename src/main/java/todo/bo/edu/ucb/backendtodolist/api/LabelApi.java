package todo.bo.edu.ucb.backendtodolist.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import todo.bo.edu.ucb.backendtodolist.bl.LabelBl;
import todo.bo.edu.ucb.backendtodolist.dto.LabelDto;

import java.net.URI;
import java.util.*;

@RestController
@RequestMapping("/api/v1/")
public class LabelApi {
    @Autowired
    private LabelBl labelBl;
    private static final Logger log = LoggerFactory.getLogger(TaskApi.class);

    @GetMapping("label/")
    private ResponseEntity<List<LabelDto>> getAllLabel(){
        log.info("Se esta invocando al listado de labels");
        return ResponseEntity.ok(labelBl.findAll());
    }

    @GetMapping ("user/{id}/label") // Encuentra el label segun el id de usuario
    public ResponseEntity<List<LabelDto>> findLabelByUserinfo(@PathVariable("id") int iduserinfo){
        log.info("Se esta listando los labels sedun el usuario");
        return ResponseEntity.ok(labelBl.findAllByUserinfo(iduserinfo));
    }

    @PostMapping("labels/")
    public ResponseEntity<String> saveNewLabel(@RequestBody LabelDto labelDto) {
        try {
            log.info("Llama al método para crear un nuevo label");
            boolean labelSaved = labelBl.create(labelDto);
            if(labelSaved){
                LabelDto labelSaving = labelBl.save(labelDto);
                log.info("Devuelve una respuesta con el label creado y su ubicación");
                ResponseEntity
                        .created(new URI("/api/v1/labels/" + labelSaving.getId_label()))
                        .body(labelSaved);
                return ResponseEntity.ok("New Label successful");
            }
            else{
                return ResponseEntity.status(401).body("Label register failed");
            }

        } catch (Exception e) {
            log.error("Error: "+e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("label/{id}")
    public ResponseEntity<Void> deleteLabel(@PathVariable("id") Integer idlabel){
        try {
            labelBl.deleteById(idlabel);
            return ResponseEntity.ok().build();
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @PutMapping("label/{id}")
    public ResponseEntity<Void> updateLabel(
            @PathVariable("id") int id,
            @RequestBody LabelDto updatedLabel) {
        try {
            log.info("Invocando a la funcion update del label");
            labelBl.updateLabel(id, updatedLabel.getLabel_name(), updatedLabel.getLabel_color());
            log.info("Actualizacion en orden");
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            log.error("Error: "+e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}
