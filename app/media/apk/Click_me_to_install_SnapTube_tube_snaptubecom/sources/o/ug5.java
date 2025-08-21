package o;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mobiuspace.youtube.ump.proto.ClientAbrState;
import com.mobiuspace.youtube.ump.proto.CryptoParams;
import com.mobiuspace.youtube.ump.proto.EncryptedRequest;
import com.mobiuspace.youtube.ump.proto.HttpHeader;
import com.mobiuspace.youtube.ump.proto.OnesieHeader;
import com.mobiuspace.youtube.ump.proto.OnesieHeaderType;
import com.mobiuspace.youtube.ump.proto.OnesiePlayerRequest;
import com.mobiuspace.youtube.ump.proto.OnesiePlayerResponse;
import com.mobiuspace.youtube.ump.proto.OnesieRequest;
import com.mobiuspace.youtube.ump.proto.SabrError;
import com.mobiuspace.youtube.ump.proto.StreamerContext;
import com.snaptube.dataadapter.youtube.Headers;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.youtube.ClientConfig;
import com.snaptube.plugin.HostConfigType;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import o.oc8;
import o.sg5;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class ug5 {
    public static final Random a = new Random();

    /* loaded from: classes3.dex */
    public static class a {
        public final OnesieHeader a;
        public byte[] b;

        public a(OnesieHeader onesieHeader) {
            this.a = onesieHeader;
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public final byte[] a;
        public final byte[] b;
        public final byte[] c;
        public final String d;

        public b(byte[] bArr, byte[] bArr2, byte[] bArr3, String str) {
            this.a = bArr;
            this.b = bArr2;
            this.c = bArr3;
            this.d = str;
        }
    }

    /* loaded from: classes3.dex */
    public static class c {
        public final byte[] a;
        public final String b;

        public c(byte[] bArr, String str) {
            this.a = bArr;
            this.b = str;
        }
    }

    public static List b(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader("sec-fetch-mode", "cors"));
        arrayList.add(new HttpHeader(Headers.ACCEPT_LANGUAGE, "*"));
        arrayList.add(new HttpHeader("accept", "*/*"));
        if (h08.b(str)) {
            str = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36";
        }
        arrayList.add(new HttpHeader("User-Agent", str));
        return arrayList;
    }

    public static void c(String str) {
        try {
            new URL(str);
        } catch (MalformedURLException unused) {
            throw new ExtractException(25, "url invalid, " + str);
        }
    }

    public static List d(Map map, JSONObject jSONObject) {
        ArrayList<com.mobiuspace.youtube.ump.proto.HttpHeader> arrayList = new ArrayList();
        boolean z = false;
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new HttpHeader.Builder().name((String) entry.getKey()).value((String) entry.getValue()).build());
            if ("X-Goog-Visitor-Id".equals(entry.getKey())) {
                z = true;
            }
        }
        if (!z) {
            String m = m(jSONObject);
            if (!h08.b(m)) {
                arrayList.add(new HttpHeader.Builder().name("X-Goog-Visitor-Id").value(m).build());
            }
        }
        l("convertHeaders >>>>>>>");
        for (com.mobiuspace.youtube.ump.proto.HttpHeader httpHeader : arrayList) {
            l(httpHeader.name + " = " + httpHeader.value);
        }
        return arrayList;
    }

    public static String e(String str) {
        return ByteString.decodeBase64(str).hex();
    }

    public static byte[] f(String str, c cVar) {
        List b2 = b(null);
        b2.add(new com.snaptube.video.videoextractor.net.HttpHeader("Content-Type", "text/plain"));
        b2.add(new com.snaptube.video.videoextractor.net.HttpHeader(com.snaptube.video.videoextractor.net.HttpHeader.KEY_REFERER, "https://www.youtube.com/"));
        String uri = Uri.parse(str).buildUpon().appendQueryParameter("id", cVar.b).appendQueryParameter("opr", "1").appendQueryParameter("por", "1").appendQueryParameter("rn", "1").appendQueryParameter("cmo:sensitive_content", "yes").build().toString();
        l("executePostRequest: " + uri);
        return gz8.E(uri, b2, ByteString.of(cVar.a).base64()).c();
    }

    public static j73 g(ClientConfig clientConfig, String str, Map map, JSONObject jSONObject) {
        try {
            try {
                String i = i();
                try {
                    b j = j();
                    String str2 = i.split("/initplayback")[0] + j.d;
                    c(str2);
                    try {
                        byte[] f = f(str2, n(str, map, clientConfig, j, jSONObject));
                        final LinkedList linkedList = new LinkedList();
                        new oc8(new oc8.a(f)).a(new oc8.c() { // from class: o.tg5
                            @Override // o.oc8.c
                            public final void a(oc8.b bVar) {
                                ug5.k(linkedList, bVar);
                            }
                        });
                        a h = h(linkedList);
                        if (h != null) {
                            return o(h, j.a);
                        }
                        throw new IOException("findPlayerHeader failed");
                    } catch (IOException e) {
                        throw new ExtractException(25, "executePostRequest fail", e);
                    }
                } catch (Exception e2) {
                    throw new ExtractException(25, "getTvClientConfig fail", e2);
                }
            } catch (IOException e3) {
                throw new ExtractException(25, "getRedirectorUrl fail", e3);
            }
        } catch (Exception e4) {
            if (e4 instanceof ExtractException) {
                throw ((ExtractException) e4);
            }
            throw new ExtractException(25, e4);
        }
    }

    public static a h(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            a aVar = (a) it2.next();
            if (aVar.a.type == OnesieHeaderType.PLAYER_RESPONSE) {
                return aVar;
            }
        }
        return null;
    }

    public static String i() {
        String format = String.format("%s?source=youtube&itag=0&pvi=0&pai=0&owc=yes&cmo:sensitive_content=yes&alr=yes&id=%s", "https://redirector.googlevideo.com/initplayback", String.valueOf(a.nextInt(DefaultOggSeeker.MATCH_BYTE_RANGE)));
        String C = gz8.C(format, b(null));
        if (C.startsWith(Format.DOWNLOAD_HTTPS)) {
            return C;
        }
        throw new IOException("Invalid redirector response: " + format);
    }

    public static b j() {
        String C = gz8.C("https://www.youtube.com/tv_config?action_get_config=true&client=lb4&theme=cl", b("Mozilla/5.0 (ChromiumStylePlatform) Cobalt/Version"));
        if (C.startsWith(")]}")) {
            JSONObject jSONObject = new JSONObject(C.substring(4)).getJSONObject("webPlayerContextConfig").getJSONObject("WEB_PLAYER_CONTEXT_CONFIG_ID_LIVING_ROOM_WATCH").getJSONObject("onesieHotConfig");
            return new b(w00.a(jSONObject.getString("clientKey")), ByteString.decodeBase64(jSONObject.getString("encryptedClientKey")).toByteArray(), ByteString.decodeBase64(jSONObject.getString("onesieUstreamerConfig")).toByteArray(), jSONObject.getString("baseUrl"));
        }
        throw new IOException("Invalid response format");
    }

    public static /* synthetic */ void k(LinkedList linkedList, oc8.b bVar) {
        int i = bVar.a;
        if (i != 10) {
            if (i != 11) {
                if (i == 44) {
                    throw new IOException("SABR_ERROR, " + SabrError.ADAPTER.decode(bVar.c));
                }
                return;
            }
            ((a) linkedList.getLast()).b = bVar.c;
            return;
        }
        linkedList.add(new a(OnesieHeader.ADAPTER.decode(bVar.c)));
    }

    public static String m(JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject("context").getJSONObject(HostConfigType.CLIENT).getString("visitorData");
        } catch (JSONException unused) {
            return null;
        }
    }

    public static c n(String str, Map map, ClientConfig clientConfig, b bVar, JSONObject jSONObject) {
        byte[] bArr = bVar.a;
        byte[] bArr2 = bVar.b;
        byte[] bArr3 = bVar.c;
        l("playerRequestJson: " + jSONObject);
        OnesiePlayerRequest.Builder headers = new OnesiePlayerRequest.Builder().url("https://youtubei.googleapis.com/youtubei/v1/player?key=AIzaSyDCU8hByM-4DrUqRUYnGn-3llEO78bcxq8").headers(d(map, jSONObject));
        Boolean bool = Boolean.TRUE;
        try {
            sg5.a b2 = sg5.b(bArr, OnesiePlayerRequest.ADAPTER.encode(headers.proxied_by_trusted_bandaid(bool).skip_response_encryption(bool).body(jSONObject.toString()).build()));
            return new c(new OnesieRequest.Builder().player_request(new EncryptedRequest.Builder().encrypted_onesie_request(ByteString.of(b2.a)).hmac(ByteString.of(b2.b)).iv(ByteString.of(b2.c)).encrypted_client_key(ByteString.of(bArr2)).enable_compression(Boolean.FALSE).TQ(bool).YP(bool).build()).client_abr_state(new ClientAbrState.Builder().time_since_last_manual_format_selection_ms(0).last_manual_direction(0).quality(720).selected_quality_height(720).start_time_ms(0L).visibility(0).build()).streamer_context(new StreamerContext.Builder().po_token(null).field5(Collections.emptyList()).field6(Collections.emptyList()).playback_cookie(null).client_info(new StreamerContext.ClientInfo.Builder().client_version(clientConfig.getClientVersion()).build()).build()).buffered_ranges(Collections.emptyList()).onesie_ustreamer_config(ByteString.of(bArr3)).build().encode(), e(str));
        } catch (Exception e) {
            throw new ExtractException(25, "encryptRequest fail", e);
        }
    }

    public static j73 o(a aVar, byte[] bArr) {
        byte[] bArr2;
        CryptoParams cryptoParams = aVar.a.crypto_params;
        if (cryptoParams != null) {
            ByteString byteString = cryptoParams.hmac;
            ByteString byteString2 = cryptoParams.iv;
            byte[] bArr3 = aVar.b;
            if (bArr3 != null) {
                if (byteString != null && byteString2 != null) {
                    try {
                        bArr2 = sg5.a(byteString2.toByteArray(), byteString.toByteArray(), bArr3, bArr);
                    } catch (Exception e) {
                        throw new ExtractException(25, "decryptResponse fail", e);
                    }
                } else {
                    bArr2 = null;
                }
                if (bArr2 != null) {
                    bArr3 = bArr2;
                }
                OnesiePlayerResponse decode = OnesiePlayerResponse.ADAPTER.decode(bArr3);
                Integer num = decode.onesie_proxy_status;
                if (num != null && decode.http_status != null && num.intValue() == 1 && decode.http_status.intValue() == 200) {
                    j73 j73Var = new j73(decode.http_status.intValue());
                    j73Var.o(decode.body.utf8());
                    return j73Var;
                }
                throw new IOException("playerResponse is not valid");
            }
            throw new IOException("playerResponseBytes == null");
        }
        throw new IOException("Crypto params not found");
    }

    public static void l(String str) {
    }
}
