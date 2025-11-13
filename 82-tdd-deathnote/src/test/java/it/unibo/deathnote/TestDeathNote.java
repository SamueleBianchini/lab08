package it.unibo.deathnote;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestDeathNote {

    private static final int MIN_MESSAGE_LENGTH = 10;
    private static final long SLEEP = 6100;
    private static final String FRANCO = "Gianfranco";
    private static final String MARIO = "Mario";
    private static final String KARTING = "Karting accident";
    private static final String PIERO = "Gianpiero";
    private static final String HEART = "Heart attack";
    private static final String LUCA = "Gianluca";
    private static final String RAN = "Ran for too long";

    private DeathNoteImpl deathNote;

    @BeforeEach
    void setUp() {
        deathNote = new DeathNoteImpl();
    }

    @Test
    void testIllegalRule() {
        try {
            deathNote.getRule(0);
            Assertions.fail("Tried to access an illegal rule and didn't throw an error");
        } catch (final IllegalArgumentException e) {
            assertNotNull(e.getMessage());
            assertFalse(e.getMessage().isBlank());
            assertTrue(e.getMessage().length() >= MIN_MESSAGE_LENGTH);
            try {
                deathNote.getRule(-1);
                Assertions.fail("Tried to access an illegal rule and didn't throw an error");
            } catch (final IllegalArgumentException t) {
                assertNotNull(t.getMessage());
                assertFalse(t.getMessage().isBlank());
                assertTrue(t.getMessage().length() >= MIN_MESSAGE_LENGTH);
            }
        }
    }

    @Test
    void testRuleNotEmpty() {
        for (int i = 1; i <= deathNote.getRuleSet().size(); i++) {
            assertNotNull(deathNote.getRule(i));
            assertFalse(deathNote.getRule(i).isBlank());
        }
    }

    @Test
    void testHumanDeath() {
        assertFalse(deathNote.getWrittenMap().containsKey(FRANCO));
        final int namesWritten = deathNote.getWrittenMap().size();
        try {
            deathNote.writeName("");
            Assertions.fail("Tried to write a name that was empty and didn't get an error");
        } catch (final IllegalArgumentException e) {
            assertNotNull(e.getMessage());
            assertFalse(e.getMessage().isBlank());
            assertTrue(e.getMessage().length() >= MIN_MESSAGE_LENGTH);
            deathNote.writeName(FRANCO);
            assertTrue(deathNote.getWrittenMap().containsKey(FRANCO));
            assertEquals(deathNote.getWrittenMap().size(), namesWritten + 1);
        }
    }

    @Test
    void testCauseDeath() throws InterruptedException {
        try {
            deathNote.writeDeathCause("Tried to swim in lava");
            Assertions.fail("Tried to write a cause of death before a name and didn't get an error");
        } catch (final IllegalStateException e) {
            deathNote.writeName(LUCA);
            assertTrue(deathNote.getWrittenMap().get(LUCA).containsKey(HEART));
            deathNote.writeName(MARIO);
            //Dato che il controllo sul nome lo ho fatto prima assumo gia che questo sia valido e passi
            assertTrue(deathNote.writeDeathCause(KARTING));
            assertTrue(deathNote.getWrittenMap().get(MARIO).containsKey(KARTING));
            Thread.sleep(100);
            assertFalse(deathNote.writeDeathCause("Tried to swim in lava too"));
            assertTrue(deathNote.getWrittenMap().get(MARIO).containsKey(KARTING));
        }
    }

    @Test
    void testDetailsDeath() throws InterruptedException {
        try {
            deathNote.writeDetails("Was escaping from an enderman");
            Assertions.fail("Tried to write death details before the name but didn't get an error");
        } catch (final IllegalArgumentException e) {
            deathNote.writeName(PIERO);
            assertEquals(deathNote.getWrittenMap().get(PIERO).get(HEART), "");
            assertTrue(deathNote.writeDetails(RAN));
            assertEquals(deathNote.getWrittenMap().get(PIERO).get(HEART), RAN);
            deathNote.writeName("Gianmarco");
            Thread.sleep(SLEEP);
            assertFalse(deathNote.writeDetails(RAN));
            assertEquals(deathNote.getWrittenMap().get("Gianmarco").get(HEART), "");
        }
    }
}
