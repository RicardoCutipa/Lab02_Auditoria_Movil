package com.mbridge.msdk.foundation.same.net.e;

import com.mbridge.msdk.foundation.same.net.j;
import com.mbridge.msdk.foundation.same.net.k;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
/* loaded from: classes3.dex */
public final class b {
    private int a;
    private j b;
    private LinkedList<a> c = new LinkedList<>();

    /* loaded from: classes3.dex */
    public class a {
        private com.mbridge.msdk.foundation.same.net.e<Void> b;
        private com.mbridge.msdk.foundation.same.net.e.a c;
        private int d;
        private File e;
        private String f;

        private a(File file, String str, com.mbridge.msdk.foundation.same.net.e<Void> eVar) {
            this.e = file;
            this.b = eVar;
            this.f = str;
        }

        public final boolean a() {
            return this.d == 1;
        }

        public static /* synthetic */ boolean a(a aVar) {
            if (aVar.d != 0) {
                return false;
            }
            com.mbridge.msdk.foundation.same.net.e.a aVar2 = new com.mbridge.msdk.foundation.same.net.e.a(aVar.e, aVar.f);
            aVar.c = aVar2;
            aVar2.a(new com.mbridge.msdk.foundation.same.net.f<Void>() { // from class: com.mbridge.msdk.foundation.same.net.e.b.a.1
                boolean a;

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onCancel() {
                    a.this.b.onCancel();
                    this.a = true;
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onError(com.mbridge.msdk.foundation.same.net.b.a aVar3) {
                    if (!this.a) {
                        a.this.b.onError(aVar3);
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onFinish() {
                    if (!this.a) {
                        a.this.d = 3;
                        a.this.b.onFinish();
                        a aVar3 = a.this;
                        b.a(b.this, aVar3);
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onPreExecute() {
                    a.this.b.onPreExecute();
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onProgressChange(long j, long j2) {
                    a.this.b.onProgressChange(j, j2);
                }

                @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
                public final void onSuccess(k kVar) {
                    if (!this.a) {
                        a.this.b.onSuccess(kVar);
                    }
                }
            });
            aVar.d = 1;
            b.this.b.a(aVar.c);
            return true;
        }
    }

    public b(j jVar, int i) {
        this.b = jVar;
        this.a = i;
    }

    public final a a(File file, String str, com.mbridge.msdk.foundation.same.net.e<Void> eVar) {
        a aVar = new a(file, str, eVar);
        synchronized (this) {
            this.c.add(aVar);
        }
        a();
        return aVar;
    }

    private void a() {
        synchronized (this) {
            try {
                Iterator<a> it2 = this.c.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    if (it2.next().a()) {
                        i++;
                    }
                }
                if (i >= this.a) {
                    return;
                }
                Iterator<a> it3 = this.c.iterator();
                while (it3.hasNext()) {
                    if (a.a(it3.next()) && (i = i + 1) == this.a) {
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void a(b bVar, a aVar) {
        synchronized (bVar) {
            bVar.c.remove(aVar);
        }
        bVar.a();
    }
}
