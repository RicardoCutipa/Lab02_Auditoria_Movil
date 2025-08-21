package n0;

import android.util.SparseArray;
/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public static final p f2697a;

    static {
        p pVar = new p("DEFAULT", 0);
        f2697a = pVar;
        p pVar2 = new p("UNMETERED_ONLY", 1);
        p pVar3 = new p("UNMETERED_OR_DAILY", 2);
        p pVar4 = new p("FAST_IF_RADIO_AWAKE", 3);
        p pVar5 = new p("NEVER", 4);
        p pVar6 = new p("UNRECOGNIZED", 5);
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, pVar);
        sparseArray.put(1, pVar2);
        sparseArray.put(2, pVar3);
        sparseArray.put(3, pVar4);
        sparseArray.put(4, pVar5);
        sparseArray.put(-1, pVar6);
    }

    public p(String str, int i6) {
    }
}
