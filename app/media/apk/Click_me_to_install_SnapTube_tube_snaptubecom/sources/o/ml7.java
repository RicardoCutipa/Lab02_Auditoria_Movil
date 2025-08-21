package o;
/* loaded from: classes5.dex */
public abstract class ml7 extends f01 {
    public static final Integer g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    public final int f;

    public ml7(int i) {
        super(i);
        this.f = Math.min(i / 4, g.intValue());
    }
}
