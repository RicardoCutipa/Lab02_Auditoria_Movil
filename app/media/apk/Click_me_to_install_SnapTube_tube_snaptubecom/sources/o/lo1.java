package o;

import com.google.gson.annotations.SerializedName;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u0019\u001a\u0004\b+\u0010\u0011R\u001a\u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010\u0013¨\u0006."}, d2 = {"Lo/lo1;", "", "", IntentUtil.KEY_SNAPTUBE_VIDEO_ID, "videoUrl", Format.Fields.ALIAS, "fileUrl", "", "maxAge", Format.Fields.TAG, "", "qualityId", Format.Fields.MIME, "codecId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILjava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getVideoId", "b", "getVideoUrl", com.snaptube.player_guide.c.a, "getAlias", "d", "getFileUrl", "e", "J", "getMaxAge", "()J", com.snaptube.player_guide.f.c, "getTag", "g", "I", "getQualityId", com.mbridge.msdk.c.h.a, "getMime", "i", "getCodecId", "extractor_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class lo1 {
    @SerializedName(IntentUtil.KEY_SNAPTUBE_VIDEO_ID)
    @NotNull
    private final String a;
    @SerializedName("videoUrl")
    @NotNull
    private final String b;
    @SerializedName(Format.Fields.ALIAS)
    @NotNull
    private final String c;
    @SerializedName("fileUrl")
    @NotNull
    private final String d;
    @SerializedName("maxAge")
    private final long e;
    @SerializedName(Format.Fields.TAG)
    @Nullable
    private final String f;
    @SerializedName("qualityId")
    private final int g;
    @SerializedName(Format.Fields.MIME)
    @Nullable
    private final String h;
    @SerializedName("codecId")
    private final int i;

    public lo1(String str, String str2, String str3, String str4, long j, String str5, int i, String str6, int i2) {
        cr3.f(str, IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
        cr3.f(str2, "videoUrl");
        cr3.f(str3, Format.Fields.ALIAS);
        cr3.f(str4, "fileUrl");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = str5;
        this.g = i;
        this.h = str6;
        this.i = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lo1)) {
            return false;
        }
        lo1 lo1Var = (lo1) obj;
        if (cr3.a(this.a, lo1Var.a) && cr3.a(this.b, lo1Var.b) && cr3.a(this.c, lo1Var.c) && cr3.a(this.d, lo1Var.d) && this.e == lo1Var.e && cr3.a(this.f, lo1Var.f) && this.g == lo1Var.g && cr3.a(this.h, lo1Var.h) && this.i == lo1Var.i) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + gq5.a(this.e)) * 31;
        String str = this.f;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = (((hashCode2 + hashCode) * 31) + this.g) * 31;
        String str2 = this.h;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((i2 + i) * 31) + this.i;
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        long j = this.e;
        String str5 = this.f;
        int i = this.g;
        String str6 = this.h;
        int i2 = this.i;
        return "DistributedFormat(videoId=" + str + ", videoUrl=" + str2 + ", alias=" + str3 + ", fileUrl=" + str4 + ", maxAge=" + j + ", tag=" + str5 + ", qualityId=" + i + ", mime=" + str6 + ", codecId=" + i2 + ")";
    }
}
