package com.lynda.abonnementcompteur.servive;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.lynda.abonnementcompteur.dtos.VerificationRequest;
import com.lynda.abonnementcompteur.dtos.VerificationResponse;

@Service
public class ServiceVerification {

	private Map<String, Integer> attempts = new HashMap<>();

    public VerificationResponse verify(VerificationRequest request) {

        String meter = request.getMeter();

        // Initialisation si première tentative
        attempts.putIfAbsent(meter, 0);

        int currentAttempts = attempts.get(meter);

        // Vérification des transactions
        boolean valid =
                request.getT0() == 5000 &&
                request.getT1() == 3000 &&
                request.getT2() == 2000;

        // ✅ CAS 1 : Transactions valides
        if (valid) {
            attempts.put(meter, 0); // reset
            return new VerificationResponse(
                    0,
                    "Abonnement valide"
            );
        }

        // ❌ CAS 2 : Transactions incorrectes
        currentAttempts++;
        attempts.put(meter, currentAttempts);
     

        // ❌ Si 3 tentatives atteintes
        if (currentAttempts == 3) {
            return new VerificationResponse(
                    2,
                    "Abonnement échoué"
            );
        }
        
     // 🔁 Sinon on peut réessayer
        return new VerificationResponse(
                1,
                "Transactions incorrectes, veuillez réessayer"
        );
        
        
    }
    
}
