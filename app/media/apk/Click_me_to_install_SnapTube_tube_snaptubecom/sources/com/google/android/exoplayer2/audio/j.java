package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import o.ni8;
/* loaded from: classes2.dex */
public final class j extends c {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m = ni8.f;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public long f183o;

    @Override // com.google.android.exoplayer2.audio.c
    public AudioProcessor.a c(AudioProcessor.a aVar) {
        if (aVar.c == 2) {
            this.k = true;
            if (this.i == 0 && this.j == 0) {
                return AudioProcessor.a.e;
            }
            return aVar;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // com.google.android.exoplayer2.audio.c
    public void d() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // com.google.android.exoplayer2.audio.c
    public void e() {
        int i;
        if (this.k) {
            if (this.n > 0) {
                this.f183o += i / this.b.d;
            }
            this.n = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.c
    public void f() {
        this.m = ni8.f;
    }

    @Override // com.google.android.exoplayer2.audio.c, com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer getOutput() {
        int i;
        if (super.isEnded() && (i = this.n) > 0) {
            g(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.getOutput();
    }

    public long h() {
        return this.f183o;
    }

    public void i() {
        this.f183o = 0L;
    }

    @Override // com.google.android.exoplayer2.audio.c, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        if (super.isEnded() && this.n == 0) {
            return true;
        }
        return false;
    }

    public void j(int i, int i2) {
        this.i = i;
        this.j = i2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i == 0) {
            return;
        }
        int min = Math.min(i, this.l);
        this.f183o += min / this.b.d;
        this.l -= min;
        byteBuffer.position(position + min);
        if (this.l > 0) {
            return;
        }
        int i2 = i - min;
        int length = (this.n + i2) - this.m.length;
        ByteBuffer g = g(length);
        int r = ni8.r(length, 0, this.n);
        g.put(this.m, 0, r);
        int r2 = ni8.r(length - r, 0, i2);
        byteBuffer.limit(byteBuffer.position() + r2);
        g.put(byteBuffer);
        byteBuffer.limit(limit);
        int i3 = i2 - r2;
        int i4 = this.n - r;
        this.n = i4;
        byte[] bArr = this.m;
        System.arraycopy(bArr, r, bArr, 0, i4);
        byteBuffer.get(this.m, this.n, i3);
        this.n += i3;
        g.flip();
    }
}
