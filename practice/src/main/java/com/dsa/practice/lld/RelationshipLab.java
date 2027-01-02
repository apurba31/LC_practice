package com.dsa.practice.lld;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Each relationship describes a link between two classes. Team participates in two links.
 * <ul>
 * <li><b>Composition</b> &mdash; Team owns a SeasonRecord through {@link Team#record}.</li>
 * <li><b>Aggregation</b> &mdash; Team groups players through {@link Team#roster}.</li>
 * <li><b>Association</b> &mdash; Coach mentors a Player through {@link Coach#mentee}.</li>
 * </ul>
 * Java uses references in all three cases. Creation, sharing and removal of those
 * references express the ownership rules in this example.
 */
public class RelationshipLab {
    /**
     * Represents a person whose identity is independent of any roster.
     * Two players with the same name are distinct objects.
     */
    static class Player {
        /** Name used when addressing the player. */
        final String name;

        /**
         * Creates a player before any team or coach is assigned.
         * @param name player display name
         */
        Player(String name) {
            this.name = name;
        }
    }

    /**
     * Owns its season statistics and aggregates players who can also join other teams.
     * Roster changes leave the team history intact.
     */
    static class Team {

        /** Stores statistics for one team. Only the enclosing team manages this state. */
        private static class SeasonRecord {
            /** Number of victories recorded so far. */
            int wins;
        }

        /** <b>Composition</b> &mdash; This team creates its own record and never shares it. */
        private final SeasonRecord record = new SeasonRecord();

        /** <b>Aggregation</b> &mdash; Players are team members and can belong to several teams. */
        private final Set<Player> roster = new LinkedHashSet<>();

        /**
         * Adds a player once even if the same instance is supplied repeatedly.
         * @param player player joining this team
         */
        void add(Player player) {
            roster.add(player);
        }

        /**
         * Drops this membership if present. Other teams and coaches retain their references.
         * @param player player leaving this team
         */
        void remove(Player player) {
            roster.remove(player);
        }

        /**
         * Checks membership by player identity.
         * @param player player to look up
         * @return whether this roster contains the supplied instance
         */
        boolean includes(Player player) {
            return roster.contains(player);
        }

        /** Adds one victory to this team's season record. */
        void recordWin() {
            record.wins++;
        }

        /**
         * Reads the win count without exposing the mutable record.
         * @return victories recorded by this team
         */
        int wins() {
            return record.wins;
        }
    }

    /** Maintains a one-way mentoring association with at most one player at a time. */
    static class Coach {

        /** <b>Association</b> &mdash; The coach mentors a player without owning them. Initially {@code null}. */
        private Player mentee;

        /**
         * Replaces the current mentoring association without changing any roster.
         * @param player new mentee, or {@code null} to clear the association
         */
        void mentor(Player player) {
            mentee = player;
        }

        /**
         * Prints advice addressed to the current mentee.
         * @throws IllegalStateException if no mentee is assigned
         */
        void giveFeedback() {
            if (mentee == null) {
                throw new IllegalStateException("Assign a mentee first");
            }
            System.out.println(mentee.name + ", try passing earlier.");
        }
    }

    /**
     * Removes Sam from one team, exercises the mentoring link and checks both teams.
     * @param args ignored
     * @throws AssertionError if membership or wins are inconsistent
     */
    public static void main(String[] args) {
        Player sam = new Player("Sam");
        Team school = new Team();
        Team city = new Team();
        school.add(sam);
        city.add(sam);
        Coach coach = new Coach();
        coach.mentor(sam);

        school.recordWin();
        school.remove(sam);
        // Leaving one team preserves both the other membership and the mentoring link.
        coach.giveFeedback();
        System.out.println("School wins = " + school.wins() + ", city wins = " + city.wins());
        if (school.includes(sam) || !city.includes(sam) || school.wins() != 1 || city.wins() != 0) {
            throw new AssertionError("Team state should be independent");
        }
    }
}
