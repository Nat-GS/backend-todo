package todo.bo.edu.ucb.backendtodolist.api;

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

    @GetMapping("label/")
    private ResponseEntity<List<LabelDto>> getAllLabel(){
        return ResponseEntity.ok(labelBl.findAll());
    }

    @GetMapping ("user/{id}/label") // Encuentra el label segun el id de usuario
    public ResponseEntity<List<LabelDto>> findLabelByUserinfo(@PathVariable("id") int iduserinfo){
        return ResponseEntity.ok(labelBl.findAllByUserinfo(iduserinfo));
    }

    @PostMapping("label/")
    public ResponseEntity<LabelDto> saveNewLabel(@RequestBody LabelDto labeldto){ //Ingresar nuevo label
        try {
            LabelDto lavelsaved = labelBl.create(labeldto);
            return ResponseEntity.created(new URI("/api/v1/label/" + lavelsaved.getId_label())).body(lavelsaved);
        }catch (Exception e){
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
            @RequestParam(value = "newName", required = false) String newName,
            @RequestParam(value = "newColor", required = false) String newColor) {
        try {
            labelBl.updateLabel(id, newName, newColor);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }







}
