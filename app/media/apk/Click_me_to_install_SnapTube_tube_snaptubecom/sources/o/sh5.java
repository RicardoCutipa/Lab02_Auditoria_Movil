package o;

import android.content.ContentValues;
import android.database.Cursor;
import android.webkit.URLUtil;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes3.dex */
public final class sh5 {
    public static final a n = new a(null);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final String f;
    public long g;
    public final long h;
    public final String i;
    public String j;
    public long k;
    public boolean l;
    public final boolean m;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final sh5 a(Cursor cursor) {
            cr3.f(cursor, "cursor");
            String string = cursor.getString(cursor.getColumnIndex("referrer_url"));
            cr3.e(string, "cursor.getString(cursor.…ql.Columns.REFERRER_URL))");
            String string2 = cursor.getString(cursor.getColumnIndex("title"));
            cr3.e(string2, "cursor.getString(cursor.…eMediaSql.Columns.TITLE))");
            String string3 = cursor.getString(cursor.getColumnIndex(IntentUtil.COVER_URL));
            cr3.e(string3, "cursor.getString(cursor.…iaSql.Columns.COVER_URL))");
            String string4 = cursor.getString(cursor.getColumnIndex("creator"));
            long j = cursor.getLong(cursor.getColumnIndex(IntentUtil.DURATION));
            String string5 = cursor.getString(cursor.getColumnIndex("media_id"));
            cr3.e(string5, "cursor.getString(cursor.…diaSql.Columns.MEDIA_ID))");
            long j2 = cursor.getLong(cursor.getColumnIndex("added_time"));
            long j3 = cursor.getLong(cursor.getColumnIndex("modified_time"));
            String string6 = cursor.getString(cursor.getColumnIndex("extra"));
            cr3.e(string6, "cursor.getString(cursor.…eMediaSql.Columns.EXTRA))");
            return new sh5(string, string2, string3, string4, j, string5, j2, j3, string6, cursor.getString(cursor.getColumnIndex("cache_key")), cursor.getLong(cursor.getColumnIndex(Format.Fields.SIZE)), false, 2048, null);
        }

        public final String b(String str) {
            cr3.f(str, "url");
            String b = fb9.b(str);
            if (b != null && !wq7.A(b)) {
                return "YT-" + b;
            }
            String d = mg4.d(str);
            cr3.e(d, "md5Hex(url)");
            return d;
        }

        public final ContentValues c(sh5 sh5Var) {
            cr3.f(sh5Var, "media");
            ContentValues contentValues = new ContentValues();
            contentValues.put("referrer_url", sh5Var.l());
            contentValues.put("media_id", sh5Var.j());
            contentValues.put("title", sh5Var.n());
            contentValues.put(IntentUtil.COVER_URL, sh5Var.f());
            String g = sh5Var.g();
            if (g != null) {
                contentValues.put("creator", g);
            }
            contentValues.put(IntentUtil.DURATION, Long.valueOf(sh5Var.h()));
            contentValues.put("added_time", Long.valueOf(sh5Var.d()));
            contentValues.put("modified_time", Long.valueOf(sh5Var.k()));
            contentValues.put("list_index", (Integer) (-1));
            contentValues.put("extra", sh5Var.i());
            contentValues.put("cache_key", sh5Var.e());
            contentValues.put(Format.Fields.SIZE, Long.valueOf(sh5Var.m()));
            return contentValues;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sh5(String str, String str2, String str3, String str4, long j) {
        this(str, str2, str3, str4, j, null, 0L, 0L, null, null, 0L, false, 4064, null);
        cr3.f(str, "referrerUrl");
        cr3.f(str2, "title");
        cr3.f(str3, "coverUrl");
    }

    public static final sh5 c(Cursor cursor) {
        return n.a(cursor);
    }

    public static final ContentValues r(sh5 sh5Var) {
        return n.c(sh5Var);
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final long d() {
        return this.g;
    }

    public final String e() {
        return this.j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh5)) {
            return false;
        }
        sh5 sh5Var = (sh5) obj;
        if (cr3.a(this.a, sh5Var.a) && cr3.a(this.b, sh5Var.b) && cr3.a(this.c, sh5Var.c) && cr3.a(this.d, sh5Var.d) && this.e == sh5Var.e && cr3.a(this.f, sh5Var.f) && this.g == sh5Var.g && this.h == sh5Var.h && cr3.a(this.i, sh5Var.i) && cr3.a(this.j, sh5Var.j) && this.k == sh5Var.k && this.l == sh5Var.l) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.c;
    }

    public final String g() {
        return this.d;
    }

    public final long h() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode;
        int hashCode2 = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        String str = this.d;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int a2 = (((((((((((hashCode2 + hashCode) * 31) + gq5.a(this.e)) * 31) + this.f.hashCode()) * 31) + gq5.a(this.g)) * 31) + gq5.a(this.h)) * 31) + this.i.hashCode()) * 31;
        String str2 = this.j;
        if (str2 != null) {
            i = str2.hashCode();
        }
        int a3 = (((a2 + i) * 31) + gq5.a(this.k)) * 31;
        boolean z = this.l;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return a3 + i2;
    }

    public final String i() {
        return this.i;
    }

    public final String j() {
        return this.f;
    }

    public final long k() {
        return this.h;
    }

    public final String l() {
        return this.a;
    }

    public final long m() {
        return this.k;
    }

    public final String n() {
        return this.b;
    }

    public final boolean o() {
        return this.l;
    }

    public final boolean p() {
        return this.m;
    }

    public final void q(boolean z) {
        this.l = z;
    }

    public final void s() {
        this.g = System.currentTimeMillis();
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        long j = this.e;
        String str5 = this.f;
        long j2 = this.g;
        long j3 = this.h;
        String str6 = this.i;
        String str7 = this.j;
        long j4 = this.k;
        boolean z = this.l;
        return "OnlinePlaylistMedia(referrerUrl=" + str + ", title=" + str2 + ", coverUrl=" + str3 + ", creator=" + str4 + ", duration=" + j + ", mediaId=" + str5 + ", addedTime=" + j2 + ", modifiedTime=" + j3 + ", extra=" + str6 + ", cacheKey=" + str7 + ", size=" + j4 + ", isCached=" + z + ")";
    }

    public sh5(String str, String str2, String str3, String str4, long j, String str5, long j2, long j3, String str6, String str7, long j4, boolean z) {
        cr3.f(str, "referrerUrl");
        cr3.f(str2, "title");
        cr3.f(str3, "coverUrl");
        cr3.f(str5, "mediaId");
        cr3.f(str6, "extra");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = str5;
        this.g = j2;
        this.h = j3;
        this.i = str6;
        this.j = str7;
        this.k = j4;
        this.l = z;
        this.m = URLUtil.isNetworkUrl(str);
    }

    public /* synthetic */ sh5(String str, String str2, String str3, String str4, long j, String str5, long j2, long j3, String str6, String str7, long j4, boolean z, int i, nf1 nf1Var) {
        this(str, str2, str3, str4, (i & 16) != 0 ? -1L : j, (i & 32) != 0 ? n.b(str) : str5, (i & 64) != 0 ? System.currentTimeMillis() : j2, (i & 128) != 0 ? System.currentTimeMillis() : j3, (i & 256) != 0 ? "" : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? 0L : j4, (i & 2048) != 0 ? false : z);
    }
}
