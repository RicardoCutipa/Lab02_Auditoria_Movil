package com.wandoujia.download.rpc;

import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mobiuspace.youtube.ump.UmpException;
import com.mobiuspace.youtube.ump.proto.BufferedRange;
import com.mobiuspace.youtube.ump.proto.ClientAbrState;
import com.mobiuspace.youtube.ump.proto.FormatId;
import com.mobiuspace.youtube.ump.proto.FormatInitializationMetadata;
import com.mobiuspace.youtube.ump.proto.MediaHeader;
import com.mobiuspace.youtube.ump.proto.NextRequestPolicy;
import com.mobiuspace.youtube.ump.proto.PlaybackCookie;
import com.mobiuspace.youtube.ump.proto.SabrError;
import com.mobiuspace.youtube.ump.proto.SabrRedirect;
import com.mobiuspace.youtube.ump.proto.StreamProtectionStatus;
import com.mobiuspace.youtube.ump.proto.StreamerContext;
import com.mobiuspace.youtube.ump.proto.VideoPlaybackAbrRequest;
import com.snaptube.dataadapter.youtube.Headers;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import o.cm3;
import o.di6;
import o.ee5;
import o.fi6;
import o.fp4;
import o.gk6;
import o.jm5;
import o.kk4;
import o.mo0;
import o.no0;
import o.tc8;
import o.vb8;
import o.vn4;
import okio.ByteString;
/* loaded from: classes4.dex */
public class m {
    public static final ee5 s;
    public final String d;
    public final int e;
    public PlaybackCookie f;
    public String g;
    public final List i;
    public final List j;
    public final Map k;
    public b l;
    public volatile boolean m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f509o;
    public final boolean p;
    public final String q;
    public int r;
    public final Map a = new HashMap();
    public final Map b = new HashMap();
    public long c = 0;
    public long h = -1;

    /* loaded from: classes4.dex */
    public class a implements vb8.a {
        public a() {
        }

        @Override // o.vb8.a
        public void a(jm5 jm5Var) {
            ByteBuffer byteBuffer = jm5Var.c;
            int i = jm5Var.a;
            if (i == 35) {
                m.this.D(byteBuffer);
            } else if (i != 58) {
                switch (i) {
                    case 20:
                        m.this.C(byteBuffer);
                        return;
                    case 21:
                        m.this.B(byteBuffer);
                        return;
                    case 22:
                        m.this.y(byteBuffer);
                        return;
                    default:
                        switch (i) {
                            case 42:
                                m.this.A(byteBuffer);
                                return;
                            case 43:
                                m.this.E(byteBuffer);
                                return;
                            case 44:
                                m.this.z(byteBuffer);
                                return;
                            default:
                                return;
                        }
                }
            } else {
                StreamProtectionStatus decode = StreamProtectionStatus.ADAPTER.decode(byteBuffer.array());
                m.this.n = decode.status.intValue();
                m mVar = m.this;
                mVar.t("protection code :" + decode.status);
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a(FormatInitializationMetadata formatInitializationMetadata);

        void b(List list);

        void onFinish();
    }

    static {
        ee5.a aVar = new ee5.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        s = aVar.e(30L, timeUnit).S(30L, timeUnit).m0(30L, timeUnit).c();
    }

    public m(String str, String str2, FormatId formatId, FormatId formatId2, String str3, int i) {
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.j = arrayList2;
        this.k = new HashMap();
        this.m = false;
        this.n = -1;
        this.f509o = false;
        this.r = 1;
        this.g = str;
        this.d = str2;
        this.e = i;
        if (formatId != null) {
            arrayList.add(formatId);
        }
        if (formatId2 != null) {
            arrayList2.add(formatId2);
        }
        this.p = formatId != null;
        this.q = str3;
    }

    public final void A(ByteBuffer byteBuffer) {
        FormatInitializationMetadata decode = FormatInitializationMetadata.ADAPTER.decode(byteBuffer.array());
        t(decode.toString());
        G(decode);
        b bVar = this.l;
        if (bVar != null) {
            bVar.a(decode);
        }
    }

    public final void B(ByteBuffer byteBuffer) {
        cm3 cm3Var;
        vn4 vn4Var;
        no0 no0Var = new no0(byteBuffer);
        int b2 = no0Var.b(0);
        ByteBuffer d = no0Var.d(1, no0Var.c() - 1);
        String str = (String) this.b.get(Integer.valueOf(b2));
        if (str != null && (cm3Var = (cm3) this.a.get(str)) != null && (vn4Var = (vn4) cm3Var.e.get(Integer.valueOf(b2))) != null) {
            vn4Var.a(d);
        }
    }

    public final void C(ByteBuffer byteBuffer) {
        MediaHeader decode = MediaHeader.ADAPTER.decode(byteBuffer.array());
        if (decode.format_id != null && decode.header_id != null) {
            t(decode.toString());
            String r = r(decode.format_id);
            cm3 cm3Var = (cm3) this.a.get(r);
            if (cm3Var == null) {
                return;
            }
            this.b.put(decode.header_id, r);
            Long l = decode.sequence_number;
            if (l == null || (!m(cm3Var, l.longValue()) && !H(decode.format_id, decode.sequence_number))) {
                cm3Var.e.put(decode.header_id, w(decode));
                BufferedRange bufferedRange = cm3Var.f;
                Long l2 = bufferedRange.duration_ms;
                Integer num = bufferedRange.end_segment_index;
                if (l2 != null && decode.duration_ms != null) {
                    l2 = Long.valueOf(l2.longValue() + decode.duration_ms.intValue());
                }
                if (num != null) {
                    num = Integer.valueOf(num.intValue() + 1);
                }
                cm3Var.f = cm3Var.f.newBuilder().duration_ms(l2).end_segment_index(num).build();
            }
        }
    }

    public final void D(ByteBuffer byteBuffer) {
        NextRequestPolicy decode = NextRequestPolicy.ADAPTER.decode(byteBuffer.array());
        this.f = decode.playback_cookie;
        t(decode.toString());
    }

    public final void E(ByteBuffer byteBuffer) {
        t("processRedirect");
        SabrRedirect decode = SabrRedirect.ADAPTER.decode(byteBuffer.array());
        if (!TextUtils.isEmpty(decode.url)) {
            this.g = decode.url;
            this.f509o = true;
            return;
        }
        throw new UmpException(-2, "redirect url is empty");
    }

    public final void F(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            cm3 cm3Var = (cm3) it2.next();
            FormatId formatId = cm3Var.a;
            if (((Set) this.k.get(formatId)) == null) {
                this.k.put(formatId, new HashSet());
            }
            for (vn4 vn4Var : cm3Var.e.values()) {
                ((Set) this.k.get(formatId)).add(Long.valueOf(vn4Var.f));
            }
        }
    }

    public final void G(FormatInitializationMetadata formatInitializationMetadata) {
        FormatId formatId = formatInitializationMetadata.format_id;
        if (formatId == null) {
            return;
        }
        String r = r(formatId);
        if (!this.a.containsKey(r)) {
            cm3 cm3Var = new cm3();
            cm3Var.a = formatInitializationMetadata.format_id;
            cm3Var.b = formatInitializationMetadata.end_time_ms.intValue();
            cm3Var.c = formatInitializationMetadata.mime_type;
            cm3Var.d = formatInitializationMetadata.field4.intValue();
            cm3Var.e = new TreeMap();
            cm3Var.f = new BufferedRange.Builder().format_id(formatInitializationMetadata.format_id).start_time_ms(0L).duration_ms(0L).start_segment_index(1).end_segment_index(0).build();
            this.a.put(r, cm3Var);
            if (cm3Var.b()) {
                long j = cm3Var.b;
                if (j > 0) {
                    this.c = j;
                }
            }
        }
    }

    public final boolean H(FormatId formatId, Long l) {
        Set set = (Set) this.k.get(formatId);
        if (set == null) {
            return false;
        }
        return set.contains(l);
    }

    public void I(long j) {
        t("setStartTimeMs: " + j);
        if (j <= 0) {
            j = -1;
        }
        this.h = j;
    }

    public final kk4 j() {
        ClientAbrState.MediaType mediaType;
        ClientAbrState.Builder selected_quality_height = new ClientAbrState.Builder().last_manual_direction(0).time_since_last_manual_format_selection_ms(0).quality(Integer.valueOf(this.e)).selected_quality_height(Integer.valueOf(this.e));
        long j = this.h;
        if (j <= 0) {
            j = 0;
        }
        ClientAbrState.Builder visibility = selected_quality_height.start_time_ms(Long.valueOf(j)).visibility(0);
        if (this.p) {
            mediaType = ClientAbrState.MediaType.MEDIA_TYPE_DEFAULT;
        } else {
            mediaType = ClientAbrState.MediaType.MEDIA_TYPE_AUDIO;
        }
        return new kk4(visibility.media_type(mediaType).build(), this.j, this.i);
    }

    public void k() {
        this.m = true;
    }

    public final void l() {
        this.b.clear();
        for (cm3 cm3Var : this.a.values()) {
            cm3Var.e.clear();
        }
        this.f509o = false;
        t("clear sequenceList");
    }

    public final boolean m(cm3 cm3Var, long j) {
        Iterator it2 = cm3Var.e.values().iterator();
        while (it2.hasNext()) {
            if (((vn4) it2.next()).f == j) {
                return true;
            }
        }
        return false;
    }

    public void n(b bVar) {
        this.l = bVar;
        while (!this.m) {
            try {
                long j = this.c;
                if (j > 0 && this.h >= j) {
                    return;
                }
                l();
                t("########################################################");
                t("request start " + this.h);
                kk4 j2 = j();
                StringBuilder sb = new StringBuilder();
                sb.append(this.g);
                sb.append("&rn=");
                int i = this.r;
                this.r = i + 1;
                sb.append(i);
                List o2 = o(j2, sb.toString());
                if (!this.m) {
                    bVar.b(o2);
                    F(o2);
                    cm3 s2 = s(o2);
                    boolean isEmpty = s2.e.isEmpty();
                    if (!this.f509o || !isEmpty) {
                        if (!isEmpty) {
                            vn4 vn4Var = (vn4) s2.e.lastEntry().getValue();
                            if (s2.d == vn4Var.f) {
                                t("download complete");
                                bVar.onFinish();
                                return;
                            }
                            long j3 = vn4Var.d + vn4Var.e;
                            if (j3 > this.h) {
                                this.h = j3;
                            } else {
                                throw new UmpException(-100, "startTimeMs invalid");
                            }
                        } else {
                            throw new UmpException(-5, "sequenceMap is empty, protect code is " + this.n);
                        }
                    }
                } else {
                    t("canceled ");
                    throw new UmpException(-7, "canceled");
                }
            } catch (UmpException e) {
                throw e;
            } catch (IOException e2) {
                throw new UmpException(-3, e2);
            } catch (Exception e3) {
                throw new UmpException(-100, e3);
            }
        }
    }

    public final List o(kk4 kk4Var, String str) {
        ByteString byteString;
        StreamerContext.Builder client_info = new StreamerContext.Builder().client_info(new StreamerContext.ClientInfo.Builder().client_name(1).client_version("2.2040620.05.00").os_name("Windows").os_version("10.0").build());
        PlaybackCookie playbackCookie = this.f;
        ByteString byteString2 = null;
        if (playbackCookie != null) {
            byteString = ByteString.of(PlaybackCookie.ADAPTER.encode(playbackCookie));
        } else {
            byteString = null;
        }
        StreamerContext.Builder playback_cookie = client_info.playback_cookie(byteString);
        if (!TextUtils.isEmpty(this.q)) {
            byteString2 = ByteString.decodeBase64(this.q);
        }
        VideoPlaybackAbrRequest build = new VideoPlaybackAbrRequest.Builder().client_abr_state(kk4Var.a).selected_audio_format_ids(kk4Var.b).selected_video_format_ids(kk4Var.c).selected_format_ids(v()).video_playback_ustreamer_config(ByteString.decodeBase64(this.d)).streamer_context(playback_cookie.po_token(byteString2).field5(Collections.emptyList()).field6(Collections.emptyList()).build()).buffered_ranges(u()).field1000(Collections.emptyList()).build();
        t(build.toString());
        gk6 execute = FirebasePerfOkHttpClient.execute(s.a(new di6.a().s(str).a("accept", "*/*").a(Headers.ACCEPT_LANGUAGE, "*").a("accept-encoding", "br,gzip,deflate").a("sec-fetch-mode", "cors").a(Headers.USER_AGENT, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36").k(fi6.create(fp4.f("application/x-protobuf"), ByteString.of(VideoPlaybackAbrRequest.ADAPTER.encode(build)))).b()));
        if (execute.isSuccessful()) {
            try {
                return x(execute.a().bytes());
            } catch (IOException e) {
                throw new UmpException(-5, e);
            }
        }
        throw new UmpException(-4, "[" + execute.f() + "] " + execute.v());
    }

    public final void p(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((cm3) it2.next()).g = this.h;
        }
    }

    public final cm3 q(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            cm3 cm3Var = (cm3) it2.next();
            if (cm3Var.c.contains("video")) {
                return cm3Var;
            }
        }
        return null;
    }

    public final String r(FormatId formatId) {
        return formatId.itag + ";" + formatId.last_modified;
    }

    public final cm3 s(List list) {
        cm3 cm3Var;
        if (this.p) {
            cm3Var = q(list);
        } else {
            cm3Var = (cm3) list.get(0);
        }
        if (cm3Var != null) {
            return cm3Var;
        }
        throw new UmpException(-100, "can`t find target format");
    }

    public final void t(String str) {
        tc8.h(str);
    }

    public final List u() {
        ArrayList arrayList = new ArrayList();
        for (cm3 cm3Var : this.a.values()) {
            arrayList.add(cm3Var.f);
        }
        return arrayList;
    }

    public final List v() {
        ArrayList arrayList = new ArrayList();
        for (cm3 cm3Var : this.a.values()) {
            arrayList.add(cm3Var.a);
        }
        return arrayList;
    }

    public final vn4 w(MediaHeader mediaHeader) {
        int i;
        int i2;
        int i3;
        long j;
        long j2;
        int i4;
        long j3;
        Integer num = mediaHeader.header_id;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        Integer num2 = mediaHeader.itag;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        FormatId formatId = mediaHeader.format_id;
        Integer num3 = mediaHeader.start_ms;
        if (num3 != null) {
            i3 = num3.intValue();
        } else {
            i3 = 0;
        }
        Integer num4 = mediaHeader.duration_ms;
        if (num4 != null) {
            j = num4.intValue();
        } else {
            j = 0;
        }
        Long l = mediaHeader.sequence_number;
        if (l != null) {
            j2 = l.longValue();
        } else {
            j2 = 0;
        }
        Integer num5 = mediaHeader.start_data_range;
        if (num5 != null) {
            i4 = num5.intValue();
        } else {
            i4 = 0;
        }
        Long l2 = mediaHeader.content_length;
        if (l2 != null) {
            j3 = l2.longValue();
        } else {
            j3 = 0;
        }
        return new vn4(i, i2, formatId, i3, j, j2, i4, j3);
    }

    public final List x(byte[] bArr) {
        vb8 vb8Var = new vb8(bArr);
        this.n = -1;
        vb8Var.a(new a());
        ArrayList arrayList = new ArrayList(this.a.values());
        p(arrayList);
        return arrayList;
    }

    public final void y(ByteBuffer byteBuffer) {
        int a2 = mo0.a(byteBuffer.get(0));
        this.b.remove(Integer.valueOf(a2));
        t("processEndOfMedia == " + a2);
    }

    public final void z(ByteBuffer byteBuffer) {
        SabrError decode = SabrError.ADAPTER.decode(byteBuffer.array());
        t("error: " + decode);
        t("error url: " + this.g);
        throw new UmpException(-1, "[" + decode.code + "] " + decode.type);
    }
}
