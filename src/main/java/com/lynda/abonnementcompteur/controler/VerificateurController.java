package com.lynda.abonnementcompteur.controler;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lynda.abonnementcompteur.dtos.VerificationRequest;
import com.lynda.abonnementcompteur.dtos.VerificationResponse;
import com.lynda.abonnementcompteur.servive.ServiceVerification;

@RestController
@RequestMapping("/api/xml")
public class VerificateurController {
 
	 private final ServiceVerification serviceVerification;

	    public VerificateurController(ServiceVerification serviceVerification) {
	        this.serviceVerification = serviceVerification;
	    }

	    @PostMapping(value="/verify" ,consumes = {MediaType.APPLICATION_XML_VALUE}, produces = {MediaType.APPLICATION_XML_VALUE})
	    public VerificationResponse verify(@RequestBody VerificationRequest request) {

	        return serviceVerification.verify(request);
	    }
}

