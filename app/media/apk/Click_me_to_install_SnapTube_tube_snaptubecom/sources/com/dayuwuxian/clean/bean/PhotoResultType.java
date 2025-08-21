package com.dayuwuxian.clean.bean;

import androidx.annotation.DrawableRes;
import androidx.annotation.Keep;
import androidx.annotation.StringRes;
import com.snaptube.ui.library.R$drawable;
import com.wandoujia.base.R$string;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B+\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/dayuwuxian/clean/bean/PhotoResultType;", "", "type", "Lsnap/clean/boost/fast/security/master/data/GarbageType;", "titleStrId", "", "iconId", "priority", "(Ljava/lang/String;ILsnap/clean/boost/fast/security/master/data/GarbageType;III)V", "getIconId", "()I", "getPriority", "getTitleStrId", "getType", "()Lsnap/clean/boost/fast/security/master/data/GarbageType;", "ScreenShot", "SamePhoto", "SimilarPhoto", "clean_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public enum PhotoResultType {
    ScreenShot(GarbageType.TYPE_SCREENSHOTS_JUNK, R$string.photo_screenshots, R$drawable.ic_screenshots, 1001),
    SamePhoto(GarbageType.TYPE_DUPLICATE_PHOTO_JUNK, R$string.photo_duplicate, R$drawable.ic_repeated_photos, 1002),
    SimilarPhoto(GarbageType.TYPE_SIMILAR_PHOTO_JUNK, R$string.photo_similar, R$drawable.ic_similar_photos, 1003);
    
    private final int iconId;
    private final int priority;
    private final int titleStrId;
    @NotNull
    private final GarbageType type;

    PhotoResultType(GarbageType garbageType, @StringRes int i, @DrawableRes int i2, int i3) {
        this.type = garbageType;
        this.titleStrId = i;
        this.iconId = i2;
        this.priority = i3;
    }

    public final int getIconId() {
        return this.iconId;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getTitleStrId() {
        return this.titleStrId;
    }

    @NotNull
    public final GarbageType getType() {
        return this.type;
    }
}
