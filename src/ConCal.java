/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class ConCal {
    // Logger for logging potential errors
    private static final Logger LOGGER = Logger.getLogger(ConCal.class.getName());

    // --- Helper Class to Manage Unit Conversions (OOP Encapsulation) ---
    private class UnitConverter {
        private final Map<String, Double> units;
        private final String baseUnit;

        public UnitConverter(String baseUnit, Map<String, Double> units) {
            this.baseUnit = baseUnit;
            this.units = units;
        }
        
        // Converts the input value from its source unit to the base unit
        public double toBaseUnit(String from, double value) {
            if (units.containsKey(from)) {
                return value * units.get(from);
            }
            LOGGER.warning("Unknown 'from' unit: " + from);
            return 0; // Indicate error
        }
        
        // Converts a value from the base unit to the target unit
        public double fromBaseUnit(String to, double baseValue) {
            if (units.containsKey(to)) {
                return baseValue / units.get(to);
            }
            LOGGER.warning("Unknown 'to' unit: " + to);
            return 0; // Indicate error
        }
    }
    
    // --- Public Conversion Method (Instance Method) ---

    /**
     * Converts a value from a source unit to a target unit within a category.
     * @param category The category (Length, Weight, Temperature).
     * @param from The source unit.
     * @param to The target unit.
     * @param value The value to convert.
     * @return The converted value.
     */
    public double convert(String category, String from, String to, double value) {
        return switch (category) {
            case "Length" -> convertLength(from, to, value);
            case "Weight" -> convertWeight(from, to, value);
            case "Temperature" -> convertTemperature(from, to, value);
            default -> {
                LOGGER.warning("Unknown conversion category: " + category);
                yield 0.0;
            }
        };
    }

    // --- Private Instance Methods for Specific Conversions ---

    private double convertLength(String from, String to, double value) {
        // base unit = meter (1.0)
        Map<String, Double> lengthUnits = new HashMap<>();
        lengthUnits.put("Meter", 1.0);
        lengthUnits.put("Kilometer", 1000.0);
        lengthUnits.put("Centimeter", 0.01);
        lengthUnits.put("Millimeter", 0.001);
        lengthUnits.put("Inch", 0.0254);
        lengthUnits.put("Foot", 0.3048);

        UnitConverter converter = new UnitConverter("Meter", lengthUnits);
        double inMeters = converter.toBaseUnit(from, value);
        return converter.fromBaseUnit(to, inMeters);
    }

    private double convertWeight(String from, String to, double value) {
        // base unit = gram (1.0)
        Map<String, Double> weightUnits = new HashMap<>();
        weightUnits.put("Gram", 1.0);
        weightUnits.put("Kilogram", 1000.0);
        weightUnits.put("Milligram", 0.001);
        weightUnits.put("Pound", 453.592);
        weightUnits.put("Ounce", 28.3495);

        UnitConverter converter = new UnitConverter("Gram", weightUnits);
        double inGrams = converter.toBaseUnit(from, value);
        return converter.fromBaseUnit(to, inGrams);
    }

    private double convertTemperature(String from, String to, double value) {
        double celsius;

        // Convert from source to Celsius (Base Temperature Unit)
        celsius = switch (from) {
            case "Celsius" -> value;
            case "Fahrenheit" -> (value - 32) * 5.0 / 9.0;
            case "Kelvin" -> value - 273.15;
            default -> {
                LOGGER.warning("Unknown 'from' temperature unit: " + from);
                yield 0.0;
            }
        };

        // Convert Celsius to target
        return switch (to) {
            case "Celsius" -> celsius;
            case "Fahrenheit" -> celsius * 9.0 / 5.0 + 32.0;
            case "Kelvin" -> celsius + 273.15;
            default -> {
                LOGGER.warning("Unknown 'to' temperature unit: " + to);
                yield 0.0;
            }
        };
    }
}
