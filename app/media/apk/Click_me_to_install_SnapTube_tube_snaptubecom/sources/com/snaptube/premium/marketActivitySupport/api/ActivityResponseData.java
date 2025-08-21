package com.snaptube.premium.marketActivitySupport.api;

import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006 "}, d2 = {"Lcom/snaptube/premium/marketActivitySupport/api/ActivityResponseData;", "Ljava/io/Serializable;", "drawCount", "", "title", "", "content", "todaySwitch", "type", "message", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDrawCount", "()I", "getMessage", "getTitle", "getTodaySwitch", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ActivityResponseData implements Serializable {
    @NotNull
    private final String content;
    private final int drawCount;
    @NotNull
    private final String message;
    @NotNull
    private final String title;
    private final int todaySwitch;
    private final int type;

    public ActivityResponseData(int i, @NotNull String str, @NotNull String str2, int i2, int i3, @NotNull String str3) {
        cr3.f(str, "title");
        cr3.f(str2, "content");
        cr3.f(str3, "message");
        this.drawCount = i;
        this.title = str;
        this.content = str2;
        this.todaySwitch = i2;
        this.type = i3;
        this.message = str3;
    }

    public static /* synthetic */ ActivityResponseData copy$default(ActivityResponseData activityResponseData, int i, String str, String str2, int i2, int i3, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = activityResponseData.drawCount;
        }
        if ((i4 & 2) != 0) {
            str = activityResponseData.title;
        }
        String str4 = str;
        if ((i4 & 4) != 0) {
            str2 = activityResponseData.content;
        }
        String str5 = str2;
        if ((i4 & 8) != 0) {
            i2 = activityResponseData.todaySwitch;
        }
        int i5 = i2;
        if ((i4 & 16) != 0) {
            i3 = activityResponseData.type;
        }
        int i6 = i3;
        if ((i4 & 32) != 0) {
            str3 = activityResponseData.message;
        }
        return activityResponseData.copy(i, str4, str5, i5, i6, str3);
    }

    public final int component1() {
        return this.drawCount;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.content;
    }

    public final int component4() {
        return this.todaySwitch;
    }

    public final int component5() {
        return this.type;
    }

    @NotNull
    public final String component6() {
        return this.message;
    }

    @NotNull
    public final ActivityResponseData copy(int i, @NotNull String str, @NotNull String str2, int i2, int i3, @NotNull String str3) {
        cr3.f(str, "title");
        cr3.f(str2, "content");
        cr3.f(str3, "message");
        return new ActivityResponseData(i, str, str2, i2, i3, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActivityResponseData) {
            ActivityResponseData activityResponseData = (ActivityResponseData) obj;
            return this.drawCount == activityResponseData.drawCount && cr3.a(this.title, activityResponseData.title) && cr3.a(this.content, activityResponseData.content) && this.todaySwitch == activityResponseData.todaySwitch && this.type == activityResponseData.type && cr3.a(this.message, activityResponseData.message);
        }
        return false;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final int getDrawCount() {
        return this.drawCount;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getTodaySwitch() {
        return this.todaySwitch;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((this.drawCount * 31) + this.title.hashCode()) * 31) + this.content.hashCode()) * 31) + this.todaySwitch) * 31) + this.type) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        int i = this.drawCount;
        String str = this.title;
        String str2 = this.content;
        int i2 = this.todaySwitch;
        int i3 = this.type;
        String str3 = this.message;
        return "ActivityResponseData(drawCount=" + i + ", title=" + str + ", content=" + str2 + ", todaySwitch=" + i2 + ", type=" + i3 + ", message=" + str3 + ")";
    }
}
