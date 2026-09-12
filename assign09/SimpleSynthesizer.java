package assign09;

import java.util.ArrayList;

/**
 * Stub class of a Synthesizer
 * This version will be placed with one which actually makes sounds in the next assignment
 *
 * Documentation intentionally omitted
 *
 * @author Eric Heisler and Ben Jones
 * @version 2025-03-19
 */
public class SimpleSynthesizer {

    public enum CallType{NoteOff, SetVolume, NoteOn}
    //all calls have 2 parameters, conveniently
    public record Call(CallType type, int channel, int value){}

    public  ArrayList<Call> callLog = new ArrayList<>();

    public void noteOff(int channel, int pitch) {
        callLog.add(new Call(CallType.NoteOff, channel, pitch));
    }

    public void setVolume(int channel, int value) {
        callLog.add(new Call(CallType.SetVolume, channel, value));
    }

    public void noteOn(int channel, int pitch) {
        callLog.add(new Call(CallType.NoteOn, channel, pitch));
    }

    public String[] getInstrumentNames(){
        return new String[]{"Piano", "Cello", "Bass"};
    }
}
