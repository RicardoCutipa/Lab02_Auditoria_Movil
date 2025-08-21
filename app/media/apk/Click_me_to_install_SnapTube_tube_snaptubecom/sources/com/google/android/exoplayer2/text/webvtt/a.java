package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.webvtt.WebvttCue;
import java.util.ArrayList;
import java.util.Collections;
import o.em5;
import o.es7;
import o.ni8;
import o.sb7;
import o.xv4;
/* loaded from: classes2.dex */
public final class a extends sb7 {

    /* renamed from: o  reason: collision with root package name */
    public final em5 f220o;
    public final WebvttCue.Builder p;

    public a() {
        super("Mp4WebvttDecoder");
        this.f220o = new em5();
        this.p = new WebvttCue.Builder();
    }

    public static Cue x(em5 em5Var, WebvttCue.Builder builder, int i) {
        builder.g();
        while (i > 0) {
            if (i >= 8) {
                int k = em5Var.k();
                int k2 = em5Var.k();
                int i2 = k - 8;
                String C = ni8.C(em5Var.a, em5Var.c(), i2);
                em5Var.N(i2);
                i = (i - 8) - i2;
                if (k2 == 1937011815) {
                    b.j(C, builder);
                } else if (k2 == 1885436268) {
                    b.k(null, C.trim(), builder, Collections.emptyList());
                }
            } else {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
        }
        return builder.a();
    }

    @Override // o.sb7
    public es7 v(byte[] bArr, int i, boolean z) {
        this.f220o.K(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.f220o.a() > 0) {
            if (this.f220o.a() >= 8) {
                int k = this.f220o.k();
                if (this.f220o.k() == 1987343459) {
                    arrayList.add(x(this.f220o, this.p, k - 8));
                } else {
                    this.f220o.N(k - 8);
                }
            } else {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
        }
        return new xv4(arrayList);
    }
}
