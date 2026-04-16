public class QuantityMeasurementApp {

    // ---------------- ENUM ----------------
    enum LengthUnit {
        FEET(1.0),          // base unit
        INCH(1.0 / 12.0);  // 1 inch = 1/12 feet

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }
    }

    // ---------------- CLASS ----------------
    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        private double toFeet() {
            return unit.toFeet(value);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            QuantityLength other = (QuantityLength) obj;
            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }

        @Override
        public int hashCode() {
            return Double.hashCode(toFeet());
        }

        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit + ")";
        }
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCH);

        System.out.println("Input: " + q1 + " and " + q2);
        System.out.println("Output: Equal (" + q1.equals(q2) + ")");

        QuantityLength q3 = new QuantityLength(1.0, LengthUnit.INCH);
        QuantityLength q4 = new QuantityLength(1.0, LengthUnit.INCH);

        System.out.println("\nInput: " + q3 + " and " + q4);
        System.out.println("Output: Equal (" + q3.equals(q4) + ")");

        // Run manual tests
        runTests();
    }

    // ---------------- TEST METHODS ----------------
    public static void runTests() {

        System.out.println("\n--- Running Test Cases ---");

        // Same unit equality
        assertTrue(new QuantityLength(1.0, LengthUnit.FEET)
                        .equals(new QuantityLength(1.0, LengthUnit.FEET)),
                "Feet same value");

        assertTrue(new QuantityLength(1.0, LengthUnit.INCH)
                        .equals(new QuantityLength(1.0, LengthUnit.INCH)),
                "Inch same value");

        // Cross-unit equality
        assertTrue(new QuantityLength(1.0, LengthUnit.FEET)
                        .equals(new QuantityLength(12.0, LengthUnit.INCH)),
                "Feet to inch conversion");

        assertTrue(new QuantityLength(12.0, LengthUnit.INCH)
                        .equals(new QuantityLength(1.0, LengthUnit.FEET)),
                "Inch to feet conversion");

        // Different values
        assertFalse(new QuantityLength(1.0, LengthUnit.FEET)
                        .equals(new QuantityLength(2.0, LengthUnit.FEET)),
                "Different feet values");

        assertFalse(new QuantityLength(1.0, LengthUnit.INCH)
                        .equals(new QuantityLength(2.0, LengthUnit.INCH)),
                "Different inch values");

        // Null comparison
        assertFalse(new QuantityLength(1.0, LengthUnit.FEET).equals(null),
                "Null comparison");

        // Same reference
        QuantityLength q = new QuantityLength(1.0, LengthUnit.FEET);
        assertTrue(q.equals(q), "Same reference");

        // Invalid unit test
        try {
            new QuantityLength(1.0, null);
            System.out.println("❌ Invalid unit test failed");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Invalid unit test passed");
        }
    }

    // ---------------- SIMPLE ASSERT METHODS ----------------
    private static void assertTrue(boolean condition, String testName) {
        if (condition) {
            System.out.println("✅ " + testName + " passed");
        } else {
            System.out.println("❌ " + testName + " failed");
        }
    }

    private static void assertFalse(boolean condition, String testName) {
        assertTrue(!condition, testName);
    }
}