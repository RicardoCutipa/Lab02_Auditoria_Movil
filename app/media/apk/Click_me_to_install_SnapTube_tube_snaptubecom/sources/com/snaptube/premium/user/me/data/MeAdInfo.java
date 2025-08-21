package com.snaptube.premium.user.me.data;

import com.mbridge.msdk.MBridgeConstans;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003Jw\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\bHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006/"}, d2 = {"Lcom/snaptube/premium/user/me/data/MeAdInfo;", "Ljava/io/Serializable;", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "", "created", "creator", "icon", "id", "", "intent", "position", "region", "status", "title", "updated", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApp", "()Ljava/lang/String;", "getCreated", "getCreator", "getIcon", "getId", "()I", "getIntent", "getPosition", "getRegion", "getStatus", "getTitle", "getUpdated", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MeAdInfo implements Serializable {
    @NotNull
    private final String app;
    @NotNull
    private final String created;
    @NotNull
    private final String creator;
    @NotNull
    private final String icon;
    private final int id;
    @NotNull
    private final String intent;
    private final int position;
    @NotNull
    private final String region;
    @NotNull
    private final String status;
    @NotNull
    private final String title;
    @NotNull
    private final String updated;

    public MeAdInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, @NotNull String str5, int i2, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        cr3.f(str2, "created");
        cr3.f(str3, "creator");
        cr3.f(str4, "icon");
        cr3.f(str5, "intent");
        cr3.f(str6, "region");
        cr3.f(str7, "status");
        cr3.f(str8, "title");
        cr3.f(str9, "updated");
        this.app = str;
        this.created = str2;
        this.creator = str3;
        this.icon = str4;
        this.id = i;
        this.intent = str5;
        this.position = i2;
        this.region = str6;
        this.status = str7;
        this.title = str8;
        this.updated = str9;
    }

    @NotNull
    public final String component1() {
        return this.app;
    }

    @NotNull
    public final String component10() {
        return this.title;
    }

    @NotNull
    public final String component11() {
        return this.updated;
    }

    @NotNull
    public final String component2() {
        return this.created;
    }

    @NotNull
    public final String component3() {
        return this.creator;
    }

    @NotNull
    public final String component4() {
        return this.icon;
    }

    public final int component5() {
        return this.id;
    }

    @NotNull
    public final String component6() {
        return this.intent;
    }

    public final int component7() {
        return this.position;
    }

    @NotNull
    public final String component8() {
        return this.region;
    }

    @NotNull
    public final String component9() {
        return this.status;
    }

    @NotNull
    public final MeAdInfo copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, @NotNull String str5, int i2, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        cr3.f(str2, "created");
        cr3.f(str3, "creator");
        cr3.f(str4, "icon");
        cr3.f(str5, "intent");
        cr3.f(str6, "region");
        cr3.f(str7, "status");
        cr3.f(str8, "title");
        cr3.f(str9, "updated");
        return new MeAdInfo(str, str2, str3, str4, i, str5, i2, str6, str7, str8, str9);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MeAdInfo) {
            MeAdInfo meAdInfo = (MeAdInfo) obj;
            return cr3.a(this.app, meAdInfo.app) && cr3.a(this.created, meAdInfo.created) && cr3.a(this.creator, meAdInfo.creator) && cr3.a(this.icon, meAdInfo.icon) && this.id == meAdInfo.id && cr3.a(this.intent, meAdInfo.intent) && this.position == meAdInfo.position && cr3.a(this.region, meAdInfo.region) && cr3.a(this.status, meAdInfo.status) && cr3.a(this.title, meAdInfo.title) && cr3.a(this.updated, meAdInfo.updated);
        }
        return false;
    }

    @NotNull
    public final String getApp() {
        return this.app;
    }

    @NotNull
    public final String getCreated() {
        return this.created;
    }

    @NotNull
    public final String getCreator() {
        return this.creator;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getIntent() {
        return this.intent;
    }

    public final int getPosition() {
        return this.position;
    }

    @NotNull
    public final String getRegion() {
        return this.region;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        return (((((((((((((((((((this.app.hashCode() * 31) + this.created.hashCode()) * 31) + this.creator.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.id) * 31) + this.intent.hashCode()) * 31) + this.position) * 31) + this.region.hashCode()) * 31) + this.status.hashCode()) * 31) + this.title.hashCode()) * 31) + this.updated.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.app;
        String str2 = this.created;
        String str3 = this.creator;
        String str4 = this.icon;
        int i = this.id;
        String str5 = this.intent;
        int i2 = this.position;
        String str6 = this.region;
        String str7 = this.status;
        String str8 = this.title;
        String str9 = this.updated;
        return "MeAdInfo(app=" + str + ", created=" + str2 + ", creator=" + str3 + ", icon=" + str4 + ", id=" + i + ", intent=" + str5 + ", position=" + i2 + ", region=" + str6 + ", status=" + str7 + ", title=" + str8 + ", updated=" + str9 + ")";
    }
}
