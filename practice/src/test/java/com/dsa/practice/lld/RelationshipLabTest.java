package com.dsa.practice.lld;

import com.dsa.practice.lld.RelationshipLab.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RelationshipLabTest {
    @Test
    void eachTeamOwnsItsSeasonRecord() {
        Team school = new Team();
        Team city = new Team();
        school.recordWin();
        school.recordWin();
        assertEquals(2, school.wins());
        assertEquals(0, city.wins());
    }

    @Test
    void leavingOneTeamPreservesOtherMembership() {
        Player sam = new Player("Sam");
        Team school = new Team();
        Team city = new Team();
        school.add(sam);
        city.add(sam);
        assertTrue(school.includes(sam));
        school.remove(sam);
        assertFalse(school.includes(sam));
        assertTrue(city.includes(sam));
    }

    @Test
    void mentoringWorksWithoutTeamMembership() {
        Coach coach = new Coach();
        assertThrows(IllegalStateException.class, coach::giveFeedback);
        coach.mentor(new Player("Sam"));
        assertDoesNotThrow(coach::giveFeedback);
    }
}
