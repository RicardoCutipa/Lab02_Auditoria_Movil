package o;

import android.view.View;
import kotlin.Result;
/* loaded from: classes3.dex */
public abstract class ct0 {
    public static final View a(View view, int i) {
        cr3.f(view, "<this>");
        try {
            Result.a aVar = Result.Companion;
            return view.findViewById(i);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            Result.m508constructorimpl(kotlin.c.a(th));
            return null;
        }
    }
}
