package princ.brightaura.client.state;

public class BrightnessState {
    public final double MAX = 15.0;
    public final double MIN = 1.0;
    public double current;
    public double start;
    public double end;
    public double progress;
    public double transitionDuration;
    public boolean execTransition;
}
