package com.snaptube.premium.utils;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.utils.ImmersiveUtils;
import com.snaptube.util.ProductionEnv;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.i14;
import o.tu2;
import o.wq7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ImmersiveUtils {
    public static int b;
    public static final ImmersiveUtils a = new ImmersiveUtils();
    public static final i14 c = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.utils.ImmersiveUtils$immersiveMultiPlayerEnabled$2
        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(Config.m1().getBoolean("key.enable_immersive_multi_player", true));
        }
    });
    public static final i14 d = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.utils.ImmersiveUtils$maxHideProgressBarDuration$2
        @Override // o.tu2
        @NotNull
        public final Long invoke() {
            return Long.valueOf(Config.i1().getInt("key.hide_progress_bar_max_duration", 15) * 1000);
        }
    });
    public static final i14 e = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.utils.ImmersiveUtils$hevcDetectResult$2
        @Override // o.tu2
        @NotNull
        public final ImmersiveUtils.b invoke() {
            ImmersiveUtils.b b2;
            b2 = ImmersiveUtils.a.b();
            return b2;
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public final boolean a;

        public a(boolean z) {
            this.a = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.a == ((a) obj).a;
        }

        public int hashCode() {
            boolean z = this.a;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            boolean z = this.a;
            return "CodecInfo(isHardware=" + z + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public final a a;
        public final a b;

        public b(a aVar, a aVar2) {
            this.a = aVar;
            this.b = aVar2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                return cr3.a(this.a, bVar.a) && cr3.a(this.b, bVar.b);
            }
            return false;
        }

        public int hashCode() {
            a aVar = this.a;
            int hashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
            a aVar2 = this.b;
            return hashCode + (aVar2 != null ? aVar2.hashCode() : 0);
        }

        public String toString() {
            a aVar = this.a;
            a aVar2 = this.b;
            return "HevcDetectResult(encoderInfo=" + aVar + ", decoderInfo=" + aVar2 + ")";
        }
    }

    public final b b() {
        a aVar;
        String name;
        String name2;
        a aVar2 = null;
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            cr3.e(codecInfos, "codecList.codecInfos");
            a aVar3 = null;
            aVar = null;
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                String name3 = mediaCodecInfo.getName();
                cr3.e(name3, "codecInfo.name");
                if (StringsKt__StringsKt.R(name3, "hevc", false, 2, null)) {
                    if (mediaCodecInfo.isEncoder()) {
                        cr3.e(mediaCodecInfo.getName(), "codecInfo.name");
                        aVar3 = new a(!e(name2));
                    } else {
                        cr3.e(mediaCodecInfo.getName(), "codecInfo.name");
                        aVar = new a(!e(name));
                    }
                }
                if (aVar != null && aVar3 != null) {
                    break;
                }
            }
            aVar2 = aVar3;
        } catch (Exception e2) {
            ProductionEnv.errorLog("ImmersiveUtils", "detectHevcSupport error", e2);
            aVar = null;
        }
        return new b(aVar2, aVar);
    }

    public final long c() {
        return ((Number) d.getValue()).longValue();
    }

    public final int d() {
        return b;
    }

    public final boolean e(String str) {
        if (wq7.M(str, "OMX.google.", false, 2, null)) {
            return true;
        }
        return !wq7.M(str, "OMX.", false, 2, null);
    }

    public final void f(int i) {
        b = i;
    }
}
