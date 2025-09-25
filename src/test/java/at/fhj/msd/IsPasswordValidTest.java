package at.fhj.msd;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class IsPasswordValidTest {
    @Test
    void testInvalidatePasswordNullOrEmpty() {
        assertThrows(IllegalArgumentException.class, ()->IsPasswordValid.validatePassword(null));
        assertThrows(IllegalArgumentException.class, ()->IsPasswordValid.validatePassword(""));
        assertThrows(IllegalArgumentException.class, ()->IsPasswordValid.validatePassword("   "));

    }   

    @Test
    void testInvalidatePassword(){
        assertFalse(IsPasswordValid.validatePassword("1234567"));
        assertFalse(IsPasswordValid.validatePassword("mario0305"));
        assertFalse(IsPasswordValid.validatePassword("mario0305+"));
        assertFalse(IsPasswordValid.validatePassword("MARIOSHENOUDA"));
        assertFalse(IsPasswordValid.validatePassword("MARIO0305+++"));
    }
    @Test
    void testValidatePassword(){
        assertTrue(IsPasswordValid.validatePassword("Mario0305+"));
        assertTrue(IsPasswordValid.validatePassword("3590MarioA@@"));
        assertTrue(IsPasswordValid.validatePassword("++12345SDAa"));
    }
}
