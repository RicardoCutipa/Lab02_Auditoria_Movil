package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.os.Message;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public abstract class aeg implements Handler.Callback {
    private final long a;
    private boolean b;
    private final aeh c;
    private List<aei> d;

    public aeg(long j) {
        this(null, j);
    }

    public abstract VideoProgressUpdate a();

    public final void a(aei aeiVar) {
        this.d.add(aeiVar);
    }

    public final void b(aei aeiVar) {
        this.d.remove(aeiVar);
    }

    public final void c() {
        if (this.b) {
            this.b = false;
            this.c.c(2);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 0 && i != 1) {
            if (i == 2) {
                this.c.a(1);
            }
        } else {
            VideoProgressUpdate a = a();
            for (aei aeiVar : this.d) {
                aeiVar.a(a);
            }
            this.c.a(1, this.a);
        }
        return true;
    }

    private aeg(aeh aehVar, long j) {
        this.b = false;
        this.d = new ArrayList(1);
        this.a = j;
        this.c = new aeh(new Handler(this));
    }

    public final void b() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.c.b(0);
    }
}
