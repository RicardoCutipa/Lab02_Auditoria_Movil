package com.snaptube.premium.lyric;

import com.snaptube.premium.lyric.LyricGuideUtils;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import o.cr3;
import o.dd8;
import o.mu5;
import o.pu6;
import o.vu2;
import o.w3;
import rx.c;
/* loaded from: classes4.dex */
public final class LyricGuideUtils {
    public static final LyricGuideUtils a = new LyricGuideUtils();

    public static final void d(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void e(Throwable th) {
        ProductionEnv.logException("download guide lyric fail", th);
    }

    public final void c(List list, boolean z) {
        cr3.f(list, "urls");
        Boolean b = mu5.b(z);
        cr3.e(b, "isLyricGuideEnabled(isExternal)");
        if (b.booleanValue()) {
            c x0 = LyricManager.K(list, false).x0(pu6.d());
            final LyricGuideUtils$tryDownloadGuideDialogLyric$1 lyricGuideUtils$tryDownloadGuideDialogLyric$1 = new vu2() { // from class: com.snaptube.premium.lyric.LyricGuideUtils$tryDownloadGuideDialogLyric$1
                public final void invoke(List<SongEntity> list2) {
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((List) obj);
                    return dd8.a;
                }
            };
            x0.s0(new w3() { // from class: o.ne4
                @Override // o.w3
                public final void call(Object obj) {
                    LyricGuideUtils.d(vu2.this, obj);
                }
            }, new w3() { // from class: o.oe4
                @Override // o.w3
                public final void call(Object obj) {
                    LyricGuideUtils.e((Throwable) obj);
                }
            });
        }
    }
}
