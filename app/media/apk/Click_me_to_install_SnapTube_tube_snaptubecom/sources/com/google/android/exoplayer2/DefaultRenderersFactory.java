package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import o.a08;
import o.ga4;
import o.gl4;
import o.jh6;
import o.kv;
import o.ms4;
import o.nq8;
import o.pg0;
import o.zz7;
/* loaded from: classes2.dex */
public class DefaultRenderersFactory implements jh6 {
    public final Context a;
    public com.google.android.exoplayer2.drm.a b;
    public boolean e;
    public boolean f;
    public int c = 0;
    public long d = com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    public com.google.android.exoplayer2.mediacodec.b g = com.google.android.exoplayer2.mediacodec.b.a;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface ExtensionRendererMode {
    }

    public DefaultRenderersFactory(Context context) {
        this.a = context;
    }

    @Override // o.jh6
    public Renderer[] a(Handler handler, nq8 nq8Var, com.google.android.exoplayer2.audio.a aVar, zz7 zz7Var, ms4 ms4Var, com.google.android.exoplayer2.drm.a aVar2) {
        com.google.android.exoplayer2.drm.a aVar3;
        if (aVar2 == null) {
            aVar3 = this.b;
        } else {
            aVar3 = aVar2;
        }
        ArrayList arrayList = new ArrayList();
        com.google.android.exoplayer2.drm.a aVar4 = aVar3;
        h(this.a, this.c, this.g, aVar4, this.e, this.f, handler, nq8Var, this.d, arrayList);
        c(this.a, this.c, this.g, aVar4, this.e, this.f, b(), handler, aVar, arrayList);
        g(this.a, zz7Var, handler.getLooper(), this.c, arrayList);
        e(this.a, ms4Var, handler.getLooper(), this.c, arrayList);
        d(this.a, this.c, arrayList);
        f(this.a, handler, this.c, arrayList);
        return (Renderer[]) arrayList.toArray(new Renderer[0]);
    }

    public AudioProcessor[] b() {
        return new AudioProcessor[0];
    }

    public void c(Context context, int i, com.google.android.exoplayer2.mediacodec.b bVar, com.google.android.exoplayer2.drm.a aVar, boolean z, boolean z2, AudioProcessor[] audioProcessorArr, Handler handler, com.google.android.exoplayer2.audio.a aVar2, ArrayList arrayList) {
        String str;
        int i2;
        arrayList.add(new com.google.android.exoplayer2.audio.f(context, bVar, aVar, z, z2, handler, aVar2, new DefaultAudioSink(kv.b(context), audioProcessorArr)));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
                try {
                    arrayList.add(size, (Renderer) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.a.class, AudioProcessor[].class).newInstance(handler, aVar2, audioProcessorArr));
                    str = "DefaultRenderersFactory";
                    try {
                        ga4.f(str, "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i2;
                        i2 = size;
                        try {
                            int i3 = i2 + 1;
                            try {
                                arrayList.add(i2, (Renderer) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.a.class, AudioProcessor[].class).newInstance(handler, aVar2, audioProcessorArr));
                                ga4.f(str, "Loaded LibflacAudioRenderer.");
                            } catch (ClassNotFoundException unused2) {
                                i2 = i3;
                                i3 = i2;
                                arrayList.add(i3, (Renderer) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.a.class, AudioProcessor[].class).newInstance(handler, aVar2, audioProcessorArr));
                                ga4.f(str, "Loaded FfmpegAudioRenderer.");
                            }
                            arrayList.add(i3, (Renderer) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.a.class, AudioProcessor[].class).newInstance(handler, aVar2, audioProcessorArr));
                            ga4.f(str, "Loaded FfmpegAudioRenderer.");
                        } catch (Exception e) {
                            throw new RuntimeException("Error instantiating FLAC extension", e);
                        }
                    }
                } catch (ClassNotFoundException unused3) {
                    str = "DefaultRenderersFactory";
                }
            } catch (ClassNotFoundException unused4) {
                str = "DefaultRenderersFactory";
            }
            try {
                int i32 = i2 + 1;
                arrayList.add(i2, (Renderer) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.a.class, AudioProcessor[].class).newInstance(handler, aVar2, audioProcessorArr));
                ga4.f(str, "Loaded LibflacAudioRenderer.");
            } catch (ClassNotFoundException unused5) {
            }
            try {
                arrayList.add(i32, (Renderer) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.a.class, AudioProcessor[].class).newInstance(handler, aVar2, audioProcessorArr));
                ga4.f(str, "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused6) {
            } catch (Exception e2) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e2);
            }
        } catch (Exception e3) {
            throw new RuntimeException("Error instantiating Opus extension", e3);
        }
    }

    public void d(Context context, int i, ArrayList arrayList) {
        arrayList.add(new pg0());
    }

    public void e(Context context, ms4 ms4Var, Looper looper, int i, ArrayList arrayList) {
        arrayList.add(new com.google.android.exoplayer2.metadata.a(ms4Var, looper));
    }

    public void f(Context context, Handler handler, int i, ArrayList arrayList) {
    }

    public void g(Context context, zz7 zz7Var, Looper looper, int i, ArrayList arrayList) {
        arrayList.add(new a08(zz7Var, looper));
    }

    public void h(Context context, int i, com.google.android.exoplayer2.mediacodec.b bVar, com.google.android.exoplayer2.drm.a aVar, boolean z, boolean z2, Handler handler, nq8 nq8Var, long j, ArrayList arrayList) {
        String str;
        int i2;
        arrayList.add(new gl4(context, bVar, j, aVar, z, z2, handler, nq8Var, 50));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
                try {
                    arrayList.add(size, (Renderer) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, nq8.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, nq8Var, 50));
                    str = "DefaultRenderersFactory";
                    try {
                        ga4.f(str, "Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i2;
                        i2 = size;
                        arrayList.add(i2, (Renderer) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, nq8.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, nq8Var, 50));
                        ga4.f(str, "Loaded Libgav1VideoRenderer.");
                    }
                } catch (ClassNotFoundException unused2) {
                    str = "DefaultRenderersFactory";
                }
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating VP9 extension", e);
            }
        } catch (ClassNotFoundException unused3) {
            str = "DefaultRenderersFactory";
        }
        try {
            arrayList.add(i2, (Renderer) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, nq8.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, nq8Var, 50));
            ga4.f(str, "Loaded Libgav1VideoRenderer.");
        } catch (ClassNotFoundException unused4) {
        } catch (Exception e2) {
            throw new RuntimeException("Error instantiating AV1 extension", e2);
        }
    }

    public DefaultRenderersFactory i(boolean z) {
        this.f = z;
        return this;
    }

    public DefaultRenderersFactory j(int i) {
        this.c = i;
        return this;
    }

    public DefaultRenderersFactory k(com.google.android.exoplayer2.mediacodec.b bVar) {
        this.g = bVar;
        return this;
    }
}
