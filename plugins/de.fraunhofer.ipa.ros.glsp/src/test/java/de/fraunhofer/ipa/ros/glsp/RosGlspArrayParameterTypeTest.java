package de.fraunhofer.ipa.ros.glsp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import de.fraunhofer.ipa.ros.glsp.model.RosDslText;
import org.junit.jupiter.api.Test;

/** An array parameter keeps the element type and default it was asked for. */
class RosGlspArrayParameterTypeTest {

    private static String render(final String type, final String defaultText) {
        return RosDslText.renderParameterType(RosDslText.createParameterType(type, defaultText), "  ");
    }

    @Test
    void elementTypeAndDefaultAreWritten() {
        assertEquals("Array [ Double ]\n  default: [ 3.14159 , -0.116 , 0.0 ]",
                render("Array[Double]", "[3.14159, -0.116, 0.0]"));
        assertEquals("Array [ Integer ]", render("Array [ Integer ]", null));
        assertEquals("Array [ Double ]\n  default: [ 1.0 , 2.0 ]", render("array[double]", "[1, 2]"));
        assertEquals("Array [ String ]\n  default: [ \"a, b\" , \"c\" ]", render("Array[String]", "[\"a, b\", c]"));
    }

    @Test
    void elementTypeComesFromTheDefault() {
        assertEquals("Array [ Integer ]\n  default: [ 1 , 2 ]", render("Array", "[1, 2]"));
        assertEquals("Array [ Double ]\n  default: [ 1.0 , 2.5 ]", render("Array", "[1, 2.5]"));
        assertEquals("Array [ Boolean ]\n  default: [ true , false ]", render("Array", "[true, false]"));
        assertEquals("Array [ String ]\n  default: [ \"1\" ]", render("Array", "[\"1\"]"));
        assertEquals("Array [ Array [ Integer ] ]\n  default: [ [ 1 ] , [ 2 , 3 ] ]",
                render("Array", "[[1], [2, 3]]"));
        assertEquals("Array [ String ]", render("Array", null));
    }

    @Test
    void aDefaultThatDoesNotFitIsRefused() {
        assertNull(RosDslText.createParameterType("Array[Integer]", "[1.5]"));
        assertNull(RosDslText.createParameterType("Array[Boolean]", "[yes]"));
        assertNull(RosDslText.createParameterType("Array[Double]", "3.0"));
        assertNull(RosDslText.createParameterType("Array", "[]"));
        assertNull(RosDslText.createParameterType("Array[Unknown]", null));
    }
}
