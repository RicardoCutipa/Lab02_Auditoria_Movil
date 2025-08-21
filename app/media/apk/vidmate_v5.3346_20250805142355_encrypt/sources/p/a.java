package p;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p.h;
import s.c;
/* compiled from: DatabaseConfiguration.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final c.InterfaceC0055c f3339a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f3340b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3341c;

    /* renamed from: d  reason: collision with root package name */
    public final h.c f3342d;
    public final List<h.b> e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f3343f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f3344g;

    public a(Context context, String str, c.InterfaceC0055c interfaceC0055c, h.c cVar, ArrayList arrayList, boolean z5, int i6, Executor executor, Executor executor2, boolean z6, boolean z7) {
        this.f3339a = interfaceC0055c;
        this.f3340b = context;
        this.f3341c = str;
        this.f3342d = cVar;
        this.e = arrayList;
        this.f3343f = z6;
        this.f3344g = z7;
    }

    public final boolean a(int i6, int i7) {
        boolean z5;
        if (i6 > i7) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((!z5 || !this.f3344g) && this.f3343f) {
            return true;
        }
        return false;
    }
}
