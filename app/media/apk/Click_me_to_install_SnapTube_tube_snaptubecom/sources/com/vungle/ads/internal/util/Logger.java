package com.vungle.ads.internal.util;

import android.util.Log;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.text.Regex;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/vungle/ads/internal/util/Logger;", "", "()V", "Companion", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes4.dex */
public final class Logger {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private static boolean enabled;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u000f\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\u000eJ'\u0010\u0013\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0014\u0010\u000eJ'\u0010\u0014\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0012J\u0011\u0010\u0015\u001a\u00020\t*\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/vungle/ads/internal/util/Logger$Companion;", "", "<init>", "()V", "", "enabled", "Lo/dd8;", "enable", "(Z)V", "", Format.Fields.TAG, "message", "", "d", "(Ljava/lang/String;Ljava/lang/String;)I", "e", "", "throwable", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", "w", "i", "eraseSensitiveData", "(Ljava/lang/String;)Ljava/lang/String;", "Z", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final int d(@NotNull String str, @NotNull String str2) {
            cr3.f(str, Format.Fields.TAG);
            cr3.f(str2, "message");
            if (!Logger.enabled) {
                return -1;
            }
            return Log.d(str, eraseSensitiveData(str2));
        }

        @JvmStatic
        public final int e(@NotNull String str, @NotNull String str2) {
            cr3.f(str, Format.Fields.TAG);
            cr3.f(str2, "message");
            if (Logger.enabled) {
                return Log.e(str, eraseSensitiveData(str2));
            }
            return -1;
        }

        public final void enable(boolean z) {
            Logger.enabled = z;
        }

        @NotNull
        public final String eraseSensitiveData(@NotNull String str) {
            cr3.f(str, "<this>");
            Pattern compile = Pattern.compile("[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}");
            cr3.e(compile, "compile(\"[\\\\d]{1,3}\\\\.[\\…[\\\\d]{1,3}\\\\.[\\\\d]{1,3}\")");
            return new Regex(compile).replace(str, "xxx.xxx.xxx.xxx");
        }

        @JvmStatic
        public final int i(@NotNull String str, @NotNull String str2) {
            cr3.f(str, Format.Fields.TAG);
            cr3.f(str2, "message");
            if (Logger.enabled) {
                return Log.i(str, eraseSensitiveData(str2));
            }
            return -1;
        }

        @JvmStatic
        public final int w(@NotNull String str, @NotNull String str2) {
            cr3.f(str, Format.Fields.TAG);
            cr3.f(str2, "message");
            if (Logger.enabled) {
                return Log.w(str, eraseSensitiveData(str2));
            }
            return -1;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }

        @JvmStatic
        public final int e(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
            cr3.f(str, Format.Fields.TAG);
            cr3.f(str2, "message");
            cr3.f(th, "throwable");
            if (Logger.enabled) {
                return Log.e(str, eraseSensitiveData(str2) + "; error: " + th.getLocalizedMessage());
            }
            return -1;
        }

        @JvmStatic
        public final int i(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
            cr3.f(str, Format.Fields.TAG);
            cr3.f(str2, "message");
            cr3.f(th, "throwable");
            if (Logger.enabled) {
                return Log.i(str, eraseSensitiveData(str2) + "; error: " + th.getLocalizedMessage());
            }
            return -1;
        }

        @JvmStatic
        public final int w(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
            cr3.f(str, Format.Fields.TAG);
            cr3.f(str2, "message");
            cr3.f(th, "throwable");
            if (Logger.enabled) {
                return Log.w(str, eraseSensitiveData(str2) + "; error: " + th.getLocalizedMessage());
            }
            return -1;
        }
    }

    @JvmStatic
    public static final int d(@NotNull String str, @NotNull String str2) {
        return Companion.d(str, str2);
    }

    @JvmStatic
    public static final int e(@NotNull String str, @NotNull String str2) {
        return Companion.e(str, str2);
    }

    @JvmStatic
    public static final int i(@NotNull String str, @NotNull String str2) {
        return Companion.i(str, str2);
    }

    @JvmStatic
    public static final int w(@NotNull String str, @NotNull String str2) {
        return Companion.w(str, str2);
    }

    @JvmStatic
    public static final int e(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
        return Companion.e(str, str2, th);
    }

    @JvmStatic
    public static final int i(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
        return Companion.i(str, str2, th);
    }

    @JvmStatic
    public static final int w(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
        return Companion.w(str, str2, th);
    }
}
