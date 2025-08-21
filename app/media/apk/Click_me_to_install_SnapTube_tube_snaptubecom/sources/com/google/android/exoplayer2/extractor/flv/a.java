package com.google.android.exoplayer2.extractor.flv;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import o.em5;
import o.eu0;
import o.x68;
/* loaded from: classes2.dex */
public final class a extends TagPayloadReader {
    public static final int[] e = {5512, 11025, 22050, 44100};
    public boolean b;
    public boolean c;
    public int d;

    public a(x68 x68Var) {
        super(x68Var);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean b(em5 em5Var) {
        String str;
        if (!this.b) {
            int z = em5Var.z();
            int i = (z >> 4) & 15;
            this.d = i;
            if (i == 2) {
                this.a.c(Format.B(null, MimeTypes.AUDIO_MPEG, null, -1, -1, 1, e[(z >> 2) & 3], null, null, 0, null));
                this.c = true;
            } else if (i != 7 && i != 8) {
                if (i != 10) {
                    throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.d);
                }
            } else {
                if (i == 7) {
                    str = MimeTypes.AUDIO_ALAW;
                } else {
                    str = MimeTypes.AUDIO_MLAW;
                }
                this.a.c(Format.A(null, str, null, -1, -1, 1, 8000, -1, null, null, 0, null));
                this.c = true;
            }
            this.b = true;
        } else {
            em5Var.N(1);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean c(em5 em5Var, long j) {
        if (this.d == 2) {
            int a = em5Var.a();
            this.a.d(em5Var, a);
            this.a.a(j, 1, a, 0, null);
            return true;
        }
        int z = em5Var.z();
        if (z == 0 && !this.c) {
            int a2 = em5Var.a();
            byte[] bArr = new byte[a2];
            em5Var.h(bArr, 0, a2);
            Pair j2 = eu0.j(bArr);
            this.a.c(Format.B(null, MimeTypes.AUDIO_AAC, null, -1, -1, ((Integer) j2.second).intValue(), ((Integer) j2.first).intValue(), Collections.singletonList(bArr), null, 0, null));
            this.c = true;
            return false;
        } else if (this.d == 10 && z != 1) {
            return false;
        } else {
            int a3 = em5Var.a();
            this.a.d(em5Var, a3);
            this.a.a(j, 1, a3, 0, null);
            return true;
        }
    }
}
