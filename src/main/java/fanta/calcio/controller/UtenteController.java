package fanta.calcio.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import fanta.calcio.bean.Esito;
import fanta.calcio.bean.UserBean;
import fanta.calcio.bean.UtenteBean;
import fanta.calcio.entity.User;
import fanta.calcio.entity.Utente;
import fanta.calcio.service.UserService;
import fanta.calcio.service.UtenteService;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/user")
public class UtenteController {
    
    @Autowired
    UtenteService utService;
    
    @Autowired
    UserService userService;
    
    @RequestMapping(value="/utente", method=RequestMethod.GET)
    public Optional<User> getUser(@RequestParam(value = "empId") Long id) {
        return userService.getById(id);
    }
    
    @RequestMapping(value="/findByUsername", method=RequestMethod.GET)
    public ResponseEntity<Esito> findByUsername(@RequestParam(value = "username") String username) {
    	User userDetails = userService.findByUsername(username);
    	Esito response = new Esito();
		if(userDetails != null) {
			response.setEsito(true);
			response.setId(userDetails.getId().intValue());
			response.setMessage(userDetails.getUsername());
			return new ResponseEntity<Esito>(response, HttpStatus.OK);
		} else {
			response.setEsito(false);
			response.setMessage("UTENTE NON TROVATO");
			return new ResponseEntity<Esito>(response, HttpStatus.OK);
		}
    }
    
	@PostMapping(value = "/cambio-pass", produces = "application/json", consumes = "application/json")
	public ResponseEntity<Esito> cambioPass(@RequestBody UserBean request){
		Esito response = new Esito();
		User u = userService.findByUsername(request.getUserName());
        u.setPassword(request.getPassword());
		if(userService.save(u) != null) {
			response.setEsito(true);
			response.setMessage("SALVATAGGIO RIUSCITO");
			return new ResponseEntity<Esito>(response, HttpStatus.OK);
		} else {
			response.setEsito(false);
			response.setMessage("SALVATAGGIO NON RIUSCITO");
			return new ResponseEntity<Esito>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping(value = "/salvaDatiUtente", produces = "application/json", consumes = "application/json")
	public ResponseEntity<Esito> salvaDatiUtente(@RequestBody UtenteBean request){
		Esito response = new Esito();
		Utente u = new Utente();
		u.setCognome(request.getCognome());
		u.setNome(request.getNome());
		u.setEmail(request.getEmail());
		u.setCompleanno(request.getCompleanno());
		u.setTelefono(request.getTelefono());
		u.setNazione(request.getNazione());
		u.setProvincia(request.getProvincia());
		u.setCitta(request.getCitta());
		u.setIduser(userService.getById(request.getIduser()).get());
        
		if(utService.save(u) != null) {
			response.setEsito(true);
			response.setMessage("SALVATAGGIO RIUSCITO");
			return new ResponseEntity<Esito>(response, HttpStatus.OK);
		} else {
			response.setEsito(false);
			response.setMessage("SALVATAGGIO NON RIUSCITO");
			return new ResponseEntity<Esito>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@RequestMapping(value="/getDatiUtente", method=RequestMethod.GET)
	public Utente getDatiUtente(Long iduser) {
		return utService.find(iduser);
	}
}
