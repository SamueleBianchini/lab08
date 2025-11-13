package it.unibo.deathnote;

import it.unibo.deathnote.api.DeathNote;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;

/**
 * Implements the interface {@link DeathNote}.
 * Manages writing and reading of names, death causes and details on the death note.
 */
public final class DeathNoteImpl implements DeathNote {

    private static final String DEFAULT_CAUSE = "Heart attack";
    private static final long DEATH_CAUSE_TIME = 40;
    private static final long SLEEP = 6100;

    private final Map<String, Map<String, String>> written;
    private long timer;
    private String lastName;

    /**
     * Creates the Map that memorises the death note.
     */
    public DeathNoteImpl() {
        written = new HashMap<>();
    }

    /**
     * Writes the details of the death of the last name inserted, only if it was inserted not more than 6100 milliseconds before.
     * Returns true if the writing is successfull, false or an exception otherwise.
     */
    @Override
    public boolean writeDetails(final String details) {
        if (written.containsKey(lastName) && !details.isBlank() && !details.isEmpty()) {
            if ((System.currentTimeMillis() - timer) <= SLEEP) {
                written.get(lastName).put(written.get(lastName).keySet().iterator().next(), details);
                return true;
            } else {
                return false;
            }
        } else {
            throw new IllegalArgumentException("The name or the details are not valid");
        }
    }

    /**
     * Returns the death cause of the name inserted as a parameter.
     */
    @Override
    public String getDeathCause(final String name) {
        if (written.containsKey(name) && written.get(name) != null && !written.get(name).isEmpty()) {
            return written.get(name).keySet().iterator().next();
        } else {
            throw new IllegalArgumentException("There is no death cause associated with this name or the name is not written");
        }
    }

    /**
     * Verifies if the name has been already written, if yes returns true, otherwise false.
     */
    @Override
    public boolean isNameWritten(final String name) {
        return written.containsKey(name);
    }

    /**
     * Returns the rule which number corresponds to the one inserted as a parameter.
     */
    @Override
    public String getRule(final int rule) {
        if (rule > 0 && rule <= RULES.size()) {
            return RULES.get(rule - 1);
        } else {
            throw new IllegalArgumentException("The rule you are trying to access does not exist");
        }
    }

    /**
     * Returns the details of the death corresponding to the name inserted as a parameter.
     */
    @Override
    public String getDeathDetails(final String name) {
        if (written.containsKey(name) && written.get(name) != null && !written.get(name).isEmpty()) {
            return this.written.get(name).values().iterator().next();
        } else {
            throw new IllegalStateException("There is no death detail associated with this name or the name is not written");
        }
    }

    /**
     * Writes a new name on the death note.
     */
    @Override
    public void writeName(final String name) {
        if (name != null && !name.isBlank() && !name.isEmpty()) {
            if (!written.containsKey(name)) {
                final Map<String, String> temp = new HashMap<>();
                temp.put(DEFAULT_CAUSE, "");
                written.put(name, temp);
                lastName = name;
                timer = System.currentTimeMillis();
            }
        } else {
            throw new IllegalArgumentException("The name you are trying to write is not valid");
        }
    }

    /**
     * Writes the death cause of the last name inserted only if it was inserted not more than 40 milliseconds before.
     * Returns true if it is succesfull, false or an exception otherwise.
     */
    @Override
    public boolean writeDeathCause(final String cause) {
        if (written.containsKey(lastName) && !cause.isBlank() && !cause.isEmpty()) {
            if ((System.currentTimeMillis() - timer) <= DEATH_CAUSE_TIME) {
                written.remove(lastName);
                final Map<String, String> temp = new HashMap<>();
                temp.put(cause, "");
                written.put(lastName, temp);
                return true;
            } else {
                return false;
            }
        } else {
            throw new IllegalStateException("The name or the death cause are not valid");
        }
    }

    /**
     * Returns a copy of the entire rules Set.
     * 
     * @return a {@link Set} of the rules of the death note.
     */
    public Set<String> getRuleSet() {
        return new HashSet<>(RULES);
    }

    /**
     * Returns a copy of the entire Map.
     * 
     * @return a {@link Map} of the names, causes and details of the death note.
     */
    public Map<String, Map<String, String>> getWrittenMap() {
        return new HashMap<>(this.written);
    }
}
