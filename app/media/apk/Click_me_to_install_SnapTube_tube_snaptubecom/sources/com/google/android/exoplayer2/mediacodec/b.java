package com.google.android.exoplayer2.mediacodec;

import java.util.List;
/* loaded from: classes2.dex */
public interface b {
    public static final b a = new a();

    /* loaded from: classes2.dex */
    public class a implements b {
        @Override // com.google.android.exoplayer2.mediacodec.b
        public List a(String str, boolean z, boolean z2) {
            return MediaCodecUtil.n(str, z, z2);
        }

        @Override // com.google.android.exoplayer2.mediacodec.b
        public com.google.android.exoplayer2.mediacodec.a getPassthroughDecoderInfo() {
            return MediaCodecUtil.s();
        }
    }

    List a(String str, boolean z, boolean z2);

    com.google.android.exoplayer2.mediacodec.a getPassthroughDecoderInfo();
}
