package o;
/* loaded from: classes4.dex */
public final class cv1 {
    public static final cv1 a = new cv1();
    public static boolean b;

    public final void a(boolean z) {
        if (z && b != z) {
            es1.h("task_progress_foreground_notification", false);
        }
        b = z;
    }
}
