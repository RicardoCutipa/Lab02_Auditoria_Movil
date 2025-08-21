package com.google.ads.interactivemedia.v3.internal;

import android.media.MediaCodec;
/* loaded from: classes2.dex */
public final class eu {
    public byte[] a;
    public int[] b;
    public int[] c;
    private final MediaCodec.CryptoInfo d;
    private final ev e;

    public eu() {
        ev evVar;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.d = cryptoInfo;
        if (vf.a >= 24) {
            evVar = new ev(cryptoInfo, (byte) 0);
        } else {
            evVar = null;
        }
        this.e = evVar;
    }

    public final void a(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.b = iArr;
        this.c = iArr2;
        this.a = bArr2;
        MediaCodec.CryptoInfo cryptoInfo = this.d;
        cryptoInfo.numSubSamples = i;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i2;
        if (vf.a >= 24) {
            this.e.a(i3, i4);
        }
    }

    public final MediaCodec.CryptoInfo a() {
        return this.d;
    }
}
