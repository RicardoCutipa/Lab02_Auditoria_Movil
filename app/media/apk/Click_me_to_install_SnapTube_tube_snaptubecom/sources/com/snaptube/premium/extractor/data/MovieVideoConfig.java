package com.snaptube.premium.extractor.data;

import android.os.Looper;
import androidx.annotation.Keep;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Set;
import kotlin.Metadata;
import net.pubnative.library.request.PubnativeRequest;
import o.b03;
import o.cr3;
import o.gq5;
import o.nn1;
import o.wq7;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class MovieVideoConfig {
    public static final MovieVideoConfig a = new MovieVideoConfig();
    public static volatile MovieVideoData b;

    @Keep
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/snaptube/premium/extractor/data/MovieVideoConfig$MovieVideoData;", "", IntentUtil.DURATION, "", PubnativeRequest.Parameters.KEYWORDS, "", "", "(JLjava/util/Set;)V", "getDuration", "()J", "getKeywords", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "extractor_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class MovieVideoData {
        private final long duration;
        @Nullable
        private final Set<String> keywords;

        public MovieVideoData(long j, @Nullable Set<String> set) {
            this.duration = j;
            this.keywords = set;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MovieVideoData copy$default(MovieVideoData movieVideoData, long j, Set set, int i, Object obj) {
            if ((i & 1) != 0) {
                j = movieVideoData.duration;
            }
            if ((i & 2) != 0) {
                set = movieVideoData.keywords;
            }
            return movieVideoData.copy(j, set);
        }

        public final long component1() {
            return this.duration;
        }

        @Nullable
        public final Set<String> component2() {
            return this.keywords;
        }

        @NotNull
        public final MovieVideoData copy(long j, @Nullable Set<String> set) {
            return new MovieVideoData(j, set);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MovieVideoData) {
                MovieVideoData movieVideoData = (MovieVideoData) obj;
                return this.duration == movieVideoData.duration && cr3.a(this.keywords, movieVideoData.keywords);
            }
            return false;
        }

        public final long getDuration() {
            return this.duration;
        }

        @Nullable
        public final Set<String> getKeywords() {
            return this.keywords;
        }

        public int hashCode() {
            int a = gq5.a(this.duration) * 31;
            Set<String> set = this.keywords;
            return a + (set == null ? 0 : set.hashCode());
        }

        @NotNull
        public String toString() {
            long j = this.duration;
            Set<String> set = this.keywords;
            return "MovieVideoData(duration=" + j + ", keywords=" + set + ")";
        }
    }

    public final MovieVideoData b() {
        if (b != null) {
            return b;
        }
        if (cr3.a(Looper.getMainLooper(), Looper.myLooper())) {
            return (MovieVideoData) xd0.e(nn1.b(), new MovieVideoConfig$getMovieVideoData$1(null));
        }
        return c();
    }

    public final MovieVideoData c() {
        String movieVideoJudgment = GlobalConfig.getMovieVideoJudgment();
        if (movieVideoJudgment == null || wq7.A(movieVideoJudgment)) {
            return null;
        }
        try {
            b = (MovieVideoData) new b03().k(movieVideoJudgment, MovieVideoData.class);
            return b;
        } catch (Exception e) {
            ProductionEnv.errorLog("MovieVideoConfig", e);
            return null;
        }
    }
}
