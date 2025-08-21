package a2;
/* compiled from: DependencyException.java */
/* loaded from: classes.dex */
public class p extends RuntimeException {
    public /* synthetic */ p(String str) {
        super(str);
    }

    public /* synthetic */ p() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
