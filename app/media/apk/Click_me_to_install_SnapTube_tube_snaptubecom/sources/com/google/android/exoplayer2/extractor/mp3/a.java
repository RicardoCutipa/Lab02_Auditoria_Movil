package com.google.android.exoplayer2.extractor.mp3;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.h17;
/* loaded from: classes2.dex */
public interface a extends h17 {

    /* renamed from: com.google.android.exoplayer2.extractor.mp3.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0211a extends h17.b implements a {
        public C0211a() {
            super(C.TIME_UNSET);
        }

        @Override // com.google.android.exoplayer2.extractor.mp3.a
        public long c() {
            return -1L;
        }

        @Override // com.google.android.exoplayer2.extractor.mp3.a
        public long getTimeUs(long j) {
            return 0L;
        }
    }

    long c();

    long getTimeUs(long j);
}
