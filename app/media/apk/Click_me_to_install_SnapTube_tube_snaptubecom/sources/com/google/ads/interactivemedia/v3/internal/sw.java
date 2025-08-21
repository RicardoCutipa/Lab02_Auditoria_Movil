package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public final class sw implements sn {
    private final Context a;
    private final List<tz> b = new ArrayList();
    private final sn c;
    private sn d;
    private sn e;
    private sn f;
    private sn g;
    private sn h;
    private sn i;
    private sn j;

    public sw(Context context, sn snVar) {
        this.a = context.getApplicationContext();
        this.c = (sn) qi.a(snVar);
    }

    private final sn d() {
        if (this.e == null) {
            sg sgVar = new sg(this.a);
            this.e = sgVar;
            a(sgVar);
        }
        return this.e;
    }

    private final sn e() {
        if (this.g == null) {
            try {
                sn snVar = (sn) Class.forName("com.google.ads.interactivemedia.v3.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.g = snVar;
                a(snVar);
            } catch (ClassNotFoundException unused) {
                Log.w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.g == null) {
                this.g = this.c;
            }
        }
        return this.g;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final void a(tz tzVar) {
        this.c.a(tzVar);
        this.b.add(tzVar);
        a(this.d, tzVar);
        a(this.e, tzVar);
        a(this.f, tzVar);
        a(this.g, tzVar);
        a(this.h, tzVar);
        a(this.i, tzVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final Map<String, List<String>> b() {
        sn snVar = this.j;
        if (snVar == null) {
            return Collections.emptyMap();
        }
        return snVar.b();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final void c() throws IOException {
        sn snVar = this.j;
        if (snVar != null) {
            try {
                snVar.c();
            } finally {
                this.j = null;
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final long a(sr srVar) throws IOException {
        qi.c(this.j == null);
        String scheme = srVar.a.getScheme();
        if (vf.a(srVar.a)) {
            String path = srVar.a.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                this.j = d();
            } else {
                if (this.d == null) {
                    sz szVar = new sz();
                    this.d = szVar;
                    a(szVar);
                }
                this.j = this.d;
            }
        } else if ("asset".equals(scheme)) {
            this.j = d();
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                sk skVar = new sk(this.a);
                this.f = skVar;
                a(skVar);
            }
            this.j = this.f;
        } else if ("rtmp".equals(scheme)) {
            this.j = e();
        } else if ("data".equals(scheme)) {
            if (this.h == null) {
                sm smVar = new sm();
                this.h = smVar;
                a(smVar);
            }
            this.j = this.h;
        } else if (RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme)) {
            if (this.i == null) {
                tw twVar = new tw(this.a);
                this.i = twVar;
                a(twVar);
            }
            this.j = this.i;
        } else {
            this.j = this.c;
        }
        return this.j.a(srVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final int a(byte[] bArr, int i, int i2) throws IOException {
        return ((sn) qi.a(this.j)).a(bArr, i, i2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final Uri a() {
        sn snVar = this.j;
        if (snVar == null) {
            return null;
        }
        return snVar.a();
    }

    private final void a(sn snVar) {
        for (int i = 0; i < this.b.size(); i++) {
            snVar.a(this.b.get(i));
        }
    }

    private static void a(sn snVar, tz tzVar) {
        if (snVar != null) {
            snVar.a(tzVar);
        }
    }
}
