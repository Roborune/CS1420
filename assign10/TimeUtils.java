package assign10;

/**
 * Helper functions for converting between ticks which are used by songs/tracks
 * and milliseconds which are used by the Java timer classes
 * @author Ben Jones
 * @version 2025-04-02
 */
public class TimeUtils {

    /**
     * The elapsed time is the time since the sequence last started.
     * If the sequence has not started or has ended, this returns zero.
     * The time is in tics, which differs from milliseconds if the
     * speed factor is not 1.0.
     *
     * @return elapsed time in tics
     */
    public double getElapsedTime(long startTimestamp, int tempo) {
        return millisToTics(System.currentTimeMillis() - startTimestamp, tempo);
    }

    /**
     * Converts a number of tics into milliseconds depending on the current tempo.
     *
     * @param tics - amount to convert
     * @param tempo - playback speed in BPM
     * @return milliseconds amount
     */
    public static int ticsToMillis(int tics, int tempo) {
        return (int)(tics / computeSpeedFactor(tempo));
    }


    /**
     * Converts a number of milliseconds into tics depending on the current tempo.
     *
     * @param milliseconds - amount to convert
     * @param tempo - playback speed (BPM)
     * @return tics amount
     */
    public static double millisToTics(long milliseconds, int tempo) {
        return milliseconds * computeSpeedFactor(tempo);
    }

    /**
     * Convert BPM to ticks per ms
     * @param tempo tempo in BPM
     * @return scale factor in ticks per ms
     */
    private static double computeSpeedFactor(int tempo)
    {
        return tempo/60000.0;
    }
}
