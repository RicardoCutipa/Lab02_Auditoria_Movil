package com.snaptube.premium.playback.history;

import android.content.Intent;
import com.snaptube.util.ProductionEnv;
import kotlin.b;
import o.cr3;
import o.dd8;
import o.i14;
import o.je4;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class VideoHistoryStackManager {
    public static final VideoHistoryStackManager a = new VideoHistoryStackManager();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.premium.playback.history.VideoHistoryStackManager$historyStacks$2
        @Override // o.tu2
        @NotNull
        public final je4 invoke() {
            return new je4(10);
        }
    });

    public final void a(String str) {
        if (str == null) {
            ProductionEnv.toastExceptionForDebugging(new IllegalArgumentException("history id should not be null"));
            dd8 dd8Var = dd8.a;
        }
    }

    public final VideoHistoryStack b(String str) {
        VideoHistoryStack videoHistoryStack = (VideoHistoryStack) c().get(str);
        if (videoHistoryStack == null) {
            VideoHistoryStack videoHistoryStack2 = new VideoHistoryStack();
            a.c().put(str, videoHistoryStack2);
            return videoHistoryStack2;
        }
        return videoHistoryStack;
    }

    public final je4 c() {
        return (je4) b.getValue();
    }

    public final Intent d(String str) {
        a(str);
        if (str != null) {
            return a.b(str).c();
        }
        return null;
    }

    public final Intent e(String str) {
        a(str);
        if (str != null) {
            return a.b(str).d();
        }
        return null;
    }

    public final void f(String str) {
        a(str);
        if (str != null) {
            a.b(str).e();
        }
    }

    public final void g(String str, Intent intent) {
        cr3.f(intent, "currentVideo");
        a(str);
        if (str != null) {
            a.b(str).f(intent);
        }
    }
}
