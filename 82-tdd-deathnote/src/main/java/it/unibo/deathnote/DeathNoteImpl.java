package it.unibo.deathnote;

import it.unibo.deathnote.api.DeathNote;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;

public class DeathNoteImpl implements DeathNote{

    private final Set<String> ruleSet = new HashSet<>();
    private final Map<String, Map<String, String>> written = new HashMap<>();

    public boolean writeDetails(String details){
        throw new NullPointerException();
    }

    public String getDeathCause(String name){
        throw new NullPointerException();
    }

    public boolean isNameWritten(String name){
        throw new NullPointerException();
    }

    public String getRule(int rule){
        throw new NullPointerException();
    }

    public String getDeathDetails(String name){
        throw new NullPointerException();
    }

    public void writeName(String name){
        throw new NullPointerException();
    }

    public boolean writeDeathCause(String cause){
        throw new NullPointerException();
    }

    public boolean writeDeathDetails(String details){
        throw new NullPointerException();
    }

    public Set<String> getRuleSet(){
        return new HashSet<>(this.ruleSet);
    }

    public Map<String, Map<String, String>> getWrittenMap(){
        return new HashMap<>(this.written);
    }
}
