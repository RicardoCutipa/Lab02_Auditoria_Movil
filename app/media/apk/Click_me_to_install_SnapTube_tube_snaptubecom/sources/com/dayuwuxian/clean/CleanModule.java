package com.dayuwuxian.clean;

import android.content.SharedPreferences;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import o.br0;
import o.cr3;
import o.nf1;
import o.xp0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/dayuwuxian/clean/CleanModule;", "", "<init>", "(Ljava/lang/String;I)V", "Lo/dd8;", "saveLastBackgroundScanTime", "()V", "", "getLastBackgroundScanTime", "()J", "", "isCacheValid", "()Z", "currentJunk", "shouldScanOnBackground", "(J)Z", "b", "(J)J", "Companion", "a", "SELDOM_APP", "SPECIAL_APP", "SCAN_JUNK", "SCAN_PHOTO", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public enum CleanModule {
    SELDOM_APP,
    SPECIAL_APP,
    SCAN_JUNK,
    SCAN_PHOTO;
    
    @NotNull
    public static final a Companion = new a(null);

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static /* synthetic */ boolean shouldScanOnBackground$default(CleanModule cleanModule, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                j = 0;
            }
            return cleanModule.shouldScanOnBackground(j);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldScanOnBackground");
    }

    public final long b(long j) {
        if (j <= 0) {
            return TimeUnit.MINUTES.toMillis(30L);
        }
        return TimeUnit.HOURS.toMillis(12L);
    }

    public final long getLastBackgroundScanTime() {
        SharedPreferences v = xp0.v();
        String lowerCase = ("last_scan_time_" + name()).toLowerCase();
        cr3.e(lowerCase, "toLowerCase(...)");
        return v.getLong(lowerCase, -1L);
    }

    public final boolean isCacheValid() {
        if (System.currentTimeMillis() - getLastBackgroundScanTime() < TimeUnit.MINUTES.toMillis(br0.e(this))) {
            return true;
        }
        return false;
    }

    public final void saveLastBackgroundScanTime() {
        SharedPreferences.Editor edit = xp0.v().edit();
        String lowerCase = ("last_scan_time_" + name()).toLowerCase();
        cr3.e(lowerCase, "toLowerCase(...)");
        edit.putLong(lowerCase, System.currentTimeMillis()).apply();
    }

    public final boolean shouldScanOnBackground(long j) {
        long lastBackgroundScanTime = getLastBackgroundScanTime();
        long currentTimeMillis = System.currentTimeMillis();
        if (lastBackgroundScanTime < 0 || lastBackgroundScanTime > currentTimeMillis || currentTimeMillis - lastBackgroundScanTime > b(j)) {
            return true;
        }
        return false;
    }
}
