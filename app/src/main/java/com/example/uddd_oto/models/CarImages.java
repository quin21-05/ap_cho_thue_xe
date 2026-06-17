package com.example.uddd_oto.models;

public class CarImages {
    // Mapping to your actual files in drawable
    public static final String TOYOTA = "res://toyota";
    public static final String MERCEDES = "res://mec";
    public static final String VINFAST = "res://vinf";
    public static final String FORD = "res://fo";
    public static final String HONDA = "res://honda";

    // Fallbacks for other brands using available images
    public static final String TOYOTA_VIOS = TOYOTA;
    public static final String TOYOTA_CAMRY = TOYOTA;
    public static final String TOYOTA_FORTUNER = TOYOTA;
    public static final String TOYOTA_INNOVA = TOYOTA;
    
    public static final String HYUNDAI_ACCENT = TOYOTA; // Fallback
    public static final String HYUNDAI_SANTAFE = TOYOTA; // Fallback
    
    public static final String KIA_SELTOS = HONDA; // Fallback
    public static final String KIA_CARNIVAL = HONDA; // Fallback
    
    public static final String HONDA_CITY = HONDA;
    public static final String HONDA_CRV = HONDA;
    
    public static final String MAZDA_CX5 = VINFAST; // Fallback
    public static final String MAZDA_3 = VINFAST; // Fallback
    
    public static final String FORD_RANGER = FORD;
    public static final String FORD_EVEREST = FORD;
    
    public static final String VINFAST_VF8 = VINFAST;
    public static final String VINFAST_VF9 = VINFAST;
    public static final String VINFAST_VF7 = VINFAST;
    public static final String VINFAST_LUX_A = VINFAST;
    
    public static final String MERCEDES_C200 = MERCEDES;
    public static final String MERCEDES_E300 = MERCEDES;
    public static final String MERCEDES_AMG_GT = MERCEDES;
    
    public static final String BMW_320I = MERCEDES; // Fallback
    public static final String BMW_520I = MERCEDES; // Fallback
    
    public static final String AUDI_A4 = MERCEDES; // Fallback
    public static final String AUDI_Q5 = MERCEDES; // Fallback
    public static final String LEXUS_RX350 = TOYOTA; // Fallback
    public static final String LEXUS_LS = TOYOTA; // Fallback
    public static final String LEXUS_ES250 = TOYOTA; // Fallback
    
    public static final String JEEP_ORANGE = FORD; // Fallback
    
    // Other brands can point to these until more images are added
    public static final String VOLVO_XC60 = MERCEDES;
    public static final String VOLVO_XC90 = MERCEDES;
    public static final String PORSCHE_911 = MERCEDES;
    public static final String PORSCHE_CAYENNE = MERCEDES;
    public static final String SUZUKI_XL7 = HONDA;
    public static final String SUZUKI_SWIFT = HONDA;
    public static final String SUBARU_FORESTER = HONDA;
    public static final String SUBARU_OUTBACK = HONDA;
    public static final String NISSAN_NAVARA = FORD;
    public static final String NISSAN_ALMERA = HONDA;
    public static final String PEUGEOT_2008 = VINFAST;
    public static final String PEUGEOT_3008 = VINFAST;
    public static final String MITSUBISHI_MOTORS_XPANDER = HONDA;
}
