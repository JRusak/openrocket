package info.openrocket.core.unit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Locale;

public class ValueTest {

	@BeforeAll
	public static void setUp() {
		// Set locale to ensure consistent formatting
		Locale.setDefault(Locale.US);
	}

	@Test
	public void testValues() {
		Value v1, v2;

		v1 = new Value(273.15, UnitGroup.UNITS_TEMPERATURE.findApproximate("F"));
		v2 = new Value(283.153, UnitGroup.UNITS_TEMPERATURE.findApproximate("C"));

		assertTrue(v1.compareTo(v2) > 0);
		assertTrue(v2.compareTo(v1) < 0);
		assertTrue(v1.compareTo(v1) == 0);
		assertTrue(v2.compareTo(v2) == 0);

		v2 = new Value(283.15, UnitGroup.UNITS_TEMPERATURE.findApproximate("K"));
		assertTrue(v1.compareTo(v2) > 0);
		assertTrue(v2.compareTo(v1) < 0);
		assertEquals(v2.toString(), "283.15 K");

		v2 = new Value(283.15, UnitGroup.UNITS_TEMPERATURE.findApproximate("F"));
		assertTrue(v1.compareTo(v2) < 0);
		assertTrue(v2.compareTo(v1) > 0);

		v1 = new Value(Double.NaN, UnitGroup.UNITS_TEMPERATURE.findApproximate("F"));
		assertTrue(v1.compareTo(v2) > 0);
		assertTrue(v2.compareTo(v1) < 0);

		v2 = new Value(Double.NaN, UnitGroup.UNITS_TEMPERATURE.findApproximate("F"));
		assertTrue(v1.compareTo(v2) == 0);
		assertTrue(v1.compareTo(v2) == 0);
		assertEquals(v1.toString(), "N/A");
		assertEquals(v2.toString(), "N/A");

	}

	@Test
	public void testStrokeWidthMicrometer() {
		// Stroke widths are stored in millimeters: 1 mm = 1000 um
		assertConversion(UnitGroup.UNITS_STROKE_WIDTH, "\u00B5m", 1000, 1);
	}

	@Test
	public void testEnergyBtu() {
		// 1 BTU heats 1 lb (453.59237 g) of water by 1 degree F (5/9 K), at 4.1868 J/(g K)
		assertConversion(UnitGroup.UNITS_ENERGY, "BTU", 1, 4.1868 * 453.59237 * 5 / 9);
	}

	@Test
	public void testBulkDensityKilogramPerCubicCentimeter() {
		// 1 m^3 = 100^3 cm^3
		assertConversion(UnitGroup.UNITS_DENSITY_BULK, "kg/cm\u00B3", 1, 100 * 100 * 100);
	}

	private static void assertConversion(UnitGroup group, String unitName, double unitValue, double baseValue) {
		Unit unit = group.getUnit(unitName);
		assertEquals(baseValue, unit.fromUnit(unitValue), 1e-8 * baseValue);
		assertEquals(unitValue, unit.toUnit(baseValue), 1e-8 * unitValue);
	}

}
