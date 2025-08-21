package com.snaptube.ads.mraid.data;

import com.snaptube.player_guide.c;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000bJ8\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u000b¨\u0006\""}, d2 = {"Lcom/snaptube/ads/mraid/data/NetWorkData;", "", "", "req_sn", "", "code", "msg", "data", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "component1", "component2", "()I", "component3", "component4", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lcom/snaptube/ads/mraid/data/NetWorkData;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getReq_sn", "b", "I", "getCode", c.a, "getMsg", "d", "getData", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class NetWorkData {
    public final String a;
    public final int b;
    public final String c;
    public final String d;

    public NetWorkData(@NotNull String str, int i, @NotNull String str2, @NotNull String str3) {
        cr3.f(str, "req_sn");
        cr3.f(str2, "msg");
        cr3.f(str3, "data");
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
    }

    public static /* synthetic */ NetWorkData copy$default(NetWorkData netWorkData, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = netWorkData.a;
        }
        if ((i2 & 2) != 0) {
            i = netWorkData.b;
        }
        if ((i2 & 4) != 0) {
            str2 = netWorkData.c;
        }
        if ((i2 & 8) != 0) {
            str3 = netWorkData.d;
        }
        return netWorkData.copy(str, i, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    @NotNull
    public final String component3() {
        return this.c;
    }

    @NotNull
    public final String component4() {
        return this.d;
    }

    @NotNull
    public final NetWorkData copy(@NotNull String str, int i, @NotNull String str2, @NotNull String str3) {
        cr3.f(str, "req_sn");
        cr3.f(str2, "msg");
        cr3.f(str3, "data");
        return new NetWorkData(str, i, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NetWorkData) {
            NetWorkData netWorkData = (NetWorkData) obj;
            return cr3.a(this.a, netWorkData.a) && this.b == netWorkData.b && cr3.a(this.c, netWorkData.c) && cr3.a(this.d, netWorkData.d);
        }
        return false;
    }

    public final int getCode() {
        return this.b;
    }

    @NotNull
    public final String getData() {
        return this.d;
    }

    @NotNull
    public final String getMsg() {
        return this.c;
    }

    @NotNull
    public final String getReq_sn() {
        return this.a;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", this.b);
        jSONObject.put("msg", this.c);
        try {
            jSONObject.put("data", new JSONObject(this.d));
        } catch (Throwable unused) {
            jSONObject.put("data", "");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("res_sn", this.a);
        jSONObject2.put("value", jSONObject);
        String jSONObject3 = jSONObject2.toString();
        cr3.e(jSONObject3, "result.toString()");
        return jSONObject3;
    }

    public /* synthetic */ NetWorkData(String str, int i, String str2, String str3, int i2, nf1 nf1Var) {
        this(str, i, str2, (i2 & 8) != 0 ? "" : str3);
    }
}
