package com.snaptube.premium.playback.detail.options;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import o.pe3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\u000f\u0010\u000ej\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/snaptube/premium/playback/detail/options/PlaybackOption;", "", "", "icon", "title", "<init>", "(Ljava/lang/String;III)V", "Lo/pe3;", "player", "", "isSupport", "(Lo/pe3;)Z", "I", "getIcon", "()I", "getTitle", "QUALITY", "CAPTIONS", "SPEED", "AUTO_PLAY", "LOOP_PLAY", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public enum PlaybackOption {
    QUALITY { // from class: com.snaptube.premium.playback.detail.options.PlaybackOption.QUALITY
        @Override // com.snaptube.premium.playback.detail.options.PlaybackOption
        public boolean isSupport(@NotNull pe3 pe3Var) {
            cr3.f(pe3Var, "player");
            return pe3Var.C();
        }
    },
    CAPTIONS { // from class: com.snaptube.premium.playback.detail.options.PlaybackOption.CAPTIONS
        @Override // com.snaptube.premium.playback.detail.options.PlaybackOption
        public boolean isSupport(@NotNull pe3 pe3Var) {
            cr3.f(pe3Var, "player");
            return pe3Var.I();
        }
    },
    SPEED { // from class: com.snaptube.premium.playback.detail.options.PlaybackOption.SPEED
        @Override // com.snaptube.premium.playback.detail.options.PlaybackOption
        public boolean isSupport(@NotNull pe3 pe3Var) {
            cr3.f(pe3Var, "player");
            return pe3Var.I();
        }
    },
    AUTO_PLAY { // from class: com.snaptube.premium.playback.detail.options.PlaybackOption.AUTO_PLAY
        @Override // com.snaptube.premium.playback.detail.options.PlaybackOption
        public boolean isSupport(@NotNull pe3 pe3Var) {
            cr3.f(pe3Var, "player");
            return pe3Var.v();
        }
    },
    LOOP_PLAY { // from class: com.snaptube.premium.playback.detail.options.PlaybackOption.LOOP_PLAY
        @Override // com.snaptube.premium.playback.detail.options.PlaybackOption
        public boolean isSupport(@NotNull pe3 pe3Var) {
            cr3.f(pe3Var, "player");
            return pe3Var.w();
        }
    };
    
    private final int icon;
    private final int title;

    /* synthetic */ PlaybackOption(int i, int i2, nf1 nf1Var) {
        this(i, i2);
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getTitle() {
        return this.title;
    }

    public abstract boolean isSupport(@NotNull pe3 pe3Var);

    PlaybackOption(@DrawableRes int i, @StringRes int i2) {
        this.icon = i;
        this.title = i2;
    }
}
