package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.webvtt.WebvttCue;
import java.util.ArrayList;
import java.util.List;
import o.em5;
import o.es7;
import o.i09;
import o.j81;
import o.sb7;
/* loaded from: classes2.dex */
public final class c extends sb7 {

    /* renamed from: o  reason: collision with root package name */
    public final b f221o;
    public final em5 p;
    public final WebvttCue.Builder q;
    public final j81 r;
    public final List s;

    public c() {
        super("WebvttDecoder");
        this.f221o = new b();
        this.p = new em5();
        this.q = new WebvttCue.Builder();
        this.r = new j81();
        this.s = new ArrayList();
    }

    public static int x(em5 em5Var) {
        int i = -1;
        int i2 = 0;
        while (i == -1) {
            i2 = em5Var.c();
            String m = em5Var.m();
            if (m == null) {
                i = 0;
            } else if ("STYLE".equals(m)) {
                i = 2;
            } else if (m.startsWith("NOTE")) {
                i = 1;
            } else {
                i = 3;
            }
        }
        em5Var.M(i2);
        return i;
    }

    public static void y(em5 em5Var) {
        do {
        } while (!TextUtils.isEmpty(em5Var.m()));
    }

    @Override // o.sb7
    public es7 v(byte[] bArr, int i, boolean z) {
        this.p.K(bArr, i);
        this.q.g();
        this.s.clear();
        try {
            i09.e(this.p);
            do {
            } while (!TextUtils.isEmpty(this.p.m()));
            ArrayList arrayList = new ArrayList();
            while (true) {
                int x = x(this.p);
                if (x != 0) {
                    if (x == 1) {
                        y(this.p);
                    } else if (x == 2) {
                        if (arrayList.isEmpty()) {
                            this.p.m();
                            this.s.addAll(this.r.d(this.p));
                        } else {
                            throw new SubtitleDecoderException("A style block was found after the first cue.");
                        }
                    } else if (x == 3 && this.f221o.i(this.p, this.q, this.s)) {
                        arrayList.add(this.q.a());
                        this.q.g();
                    }
                } else {
                    return new d(arrayList);
                }
            }
        } catch (ParserException e) {
            throw new SubtitleDecoderException(e);
        }
    }
}
