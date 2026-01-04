package com.airtribe.meditrack.util;

import com.airtribe.meditrack.constants.Constants.Specialization;
import java.util.HashMap;
import java.util.Map;

/**
 * AI BONUS FEATURE: Rule-based Expert System.
 * Matches symptoms to the correct medical specialization.
 */
public class AIHelper {

    private static final Map<String, Specialization> symptomMap = new HashMap<>();

    // Static block to initialize the "Knowledge Base"
    static {
        // Cardiology
        symptomMap.put("chest pain", Specialization.CARDIOLOGY);
        symptomMap.put("heart", Specialization.CARDIOLOGY);
        symptomMap.put("breath", Specialization.CARDIOLOGY);

        // Dermatology
        symptomMap.put("skin", Specialization.DERMATOLOGY);
        symptomMap.put("rash", Specialization.DERMATOLOGY);
        symptomMap.put("itch", Specialization.DERMATOLOGY);

        // Orthopedics
        symptomMap.put("bone", Specialization.ORTHOPEDICS);
        symptomMap.put("fracture", Specialization.ORTHOPEDICS);
        symptomMap.put("joint", Specialization.ORTHOPEDICS);

        // General
        symptomMap.put("fever", Specialization.GENERAL_PHYSICIAN);
        symptomMap.put("flu", Specialization.GENERAL_PHYSICIAN);
        symptomMap.put("cold", Specialization.GENERAL_PHYSICIAN);
    }

    /**
     * AI Logic: Scans the user's input string for keywords and predicts the specialist.
     * @param symptomDescription User's text (e.g., "I have severe chest pain")
     * @return The recommended Specialization or GENERAL_PHYSICIAN if unsure.
     */
    public static Specialization predictSpecialization(String symptomDescription) {
        String lowerInput = symptomDescription.toLowerCase();

        for (Map.Entry<String, Specialization> entry : symptomMap.entrySet()) {
            if (lowerInput.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        return Specialization.GENERAL_PHYSICIAN; // Default fallback
    }
}