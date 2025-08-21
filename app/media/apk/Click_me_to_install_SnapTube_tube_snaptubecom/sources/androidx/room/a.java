package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.room.RoomDatabase;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import o.jt7;
/* loaded from: classes.dex */
public class a {
    public final jt7.c a;
    public final Context b;
    public final String c;
    public final RoomDatabase.c d;
    public final List e;
    public final RoomDatabase.d f;
    public final List g;
    public final List h;
    public final boolean i;
    public final RoomDatabase.JournalMode j;
    public final Executor k;
    public final Executor l;
    public final boolean m;
    public final Intent n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f60o;
    public final boolean p;
    public final Set q;
    public final String r;
    public final File s;
    public final Callable t;

    public a(Context context, String str, jt7.c cVar, RoomDatabase.c cVar2, List list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set set, String str2, File file, Callable callable, RoomDatabase.d dVar, List list2, List list3) {
        this.a = cVar;
        this.b = context;
        this.c = str;
        this.d = cVar2;
        this.e = list;
        this.i = z;
        this.j = journalMode;
        this.k = executor;
        this.l = executor2;
        this.n = intent;
        this.m = intent != null;
        this.f60o = z2;
        this.p = z3;
        this.q = set;
        this.r = str2;
        this.s = file;
        this.t = callable;
        this.f = dVar;
        this.g = list2 == null ? Collections.emptyList() : list2;
        this.h = list3 == null ? Collections.emptyList() : list3;
    }

    public boolean a(int i, int i2) {
        if ((i > i2 && this.p) || !this.f60o) {
            return false;
        }
        Set set = this.q;
        if (set != null && set.contains(Integer.valueOf(i))) {
            return false;
        }
        return true;
    }
}
