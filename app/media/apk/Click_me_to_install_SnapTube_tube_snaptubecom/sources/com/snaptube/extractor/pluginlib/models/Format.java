package com.snaptube.extractor.pluginlib.models;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.ag4;
import o.hb9;
import o.yb8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
@Keep
/* loaded from: classes3.dex */
public class Format implements Cloneable, Parcelable {
    public static final String DOWNLOAD_HTTP = "http://";
    public static final String DOWNLOAD_HTTPS = "https://";
    public static final int UNKNOWN = -1;
    public static final int WEIGHT_QUALITY = 256;
    private String alias;
    private int codec;
    private String codecStandard;
    private String downloadUrl;
    private long expireTime;
    private String ext;
    private long fileSize;
    private long firstSecondOffset;
    private Map<String, List<String>> headers;
    private int height;
    private String lastModified;
    private String mime;
    private int originTag;
    private String playUrl;
    private boolean playable;
    private int quality;
    private long size;
    private String tag;
    private String thumbnail;
    private long timeToLive;
    private int width;
    public static final Parcelable.Creator<Format> CREATOR = new a();
    public static final Format INVALID_FORMAT = new Builder().h("").a();

    /* loaded from: classes3.dex */
    public static class Builder {
        public String a;
        public String b;
        public String c;
        public long d;
        public String e;
        public int f;
        public int g;
        public String h;
        public String i;
        public Map j;
        public long k;
        public long l;

        public Builder() {
        }

        public Format a() {
            Format format = new Format();
            format.setAlias(this.a);
            format.setTag(this.b);
            format.setMime(this.c);
            format.setSize(this.d);
            format.setDownloadUrl(this.e);
            format.setQuality(this.f);
            format.setCodec(this.g);
            format.setCodecStandard(this.h);
            format.setExt(this.i);
            format.setHeaders(this.j);
            format.setFirstSecondOffset(this.k);
            format.setFileSize(this.l);
            return format;
        }

        public Builder b(String str) {
            this.a = str;
            return this;
        }

        public Builder c(String str) {
            this.e = str;
            return this;
        }

        public Builder d(String str) {
            this.i = str;
            return this;
        }

        public Builder e(String str) {
            this.c = str;
            return this;
        }

        public Builder f(int i) {
            this.f = i;
            return this;
        }

        public Builder g(long j) {
            this.d = j;
            return this;
        }

        public Builder h(String str) {
            this.b = str;
            return this;
        }

        public Builder(YoutubeCodec youtubeCodec) {
            b(youtubeCodec.getAlias());
            h(youtubeCodec.getTag());
            e(youtubeCodec.getMime());
            f(youtubeCodec.getQualityId());
        }
    }

    @Keep
    /* loaded from: classes3.dex */
    public static final class Fields {
        public static final String ALIAS = "alias";
        public static final String CODEC = "codec";
        public static final String CODEC_STANDARD = "codec_standard";
        public static final String DOWNLOAD_URL = "downloadUrl";
        public static final String EXT = "ext";
        public static final String FILE_SIZE = "fileSize";
        public static final String HEADERS = "headers";
        public static final String HEIGHT = "height";
        public static final String LAST_MODIFIED = "lastModified";
        public static final String MIME = "mime";
        public static final String ORIGIN_TAG = "origin_tag";
        public static final String PLAYABLE = "playable";
        public static final String PLAY_URL = "playUrl";
        public static final String QUALITY = "quality";
        public static final String SIZE = "size";
        public static final String TAG = "tag";
        public static final String THUMBNAIL = "thumbnail";
        public static final String WIDTH = "width";

        private Fields() {
        }
    }

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public Format createFromParcel(Parcel parcel) {
            return new Format(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public Format[] newArray(int i) {
            return new Format[i];
        }
    }

    public Format() {
        this.expireTime = -1L;
        this.timeToLive = -1L;
        this.playable = true;
    }

    @NonNull
    public static Map<String, List<String>> convertHeaders(Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                hashMap.put(entry.getKey(), Arrays.asList(entry.getValue()));
            }
        }
        return hashMap;
    }

    public static Format fromJson(JSONObject jSONObject) throws JSONException {
        Format format = new Format();
        format.setAlias(jSONObject.optString(Fields.ALIAS));
        format.setTag(jSONObject.optString(Fields.TAG));
        format.setMime(jSONObject.optString(Fields.MIME));
        format.setSize(jSONObject.optLong(Fields.SIZE));
        format.setPlayUrl(jSONObject.optString(Fields.PLAY_URL));
        format.setDownloadUrl(jSONObject.optString(Fields.DOWNLOAD_URL));
        format.setQuality(jSONObject.optInt(Fields.QUALITY));
        format.setCodec(jSONObject.optInt(Fields.CODEC));
        format.setCodecStandard(jSONObject.optString(Fields.CODEC_STANDARD));
        format.setExt(jSONObject.optString(Fields.EXT));
        format.setFileSize(jSONObject.optLong(Fields.FILE_SIZE));
        format.setOriginTag(jSONObject.optInt(Fields.ORIGIN_TAG));
        format.setThumbnail(jSONObject.optString(Fields.THUMBNAIL));
        JSONObject optJSONObject = jSONObject.optJSONObject(Fields.HEADERS);
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            HashMap hashMap = new HashMap();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONArray optJSONArray = optJSONObject.optJSONArray(next);
                if (optJSONArray != null) {
                    LinkedList linkedList = new LinkedList();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        String string = optJSONArray.getString(i);
                        if (string != null) {
                            linkedList.add(string);
                        }
                    }
                    if (!linkedList.isEmpty()) {
                        hashMap.put(next, linkedList);
                    }
                } else {
                    String optString = optJSONObject.optString(next);
                    if (optString != null) {
                        hashMap.put(next, Arrays.asList(optString));
                    }
                }
            }
            format.setHeaders(hashMap);
        }
        format.setPlayable(jSONObject.optBoolean(Fields.PLAYABLE, true));
        format.setLastModified(jSONObject.optString(Fields.LAST_MODIFIED));
        format.setWidth(jSONObject.optInt("width"));
        format.setHeight(jSONObject.optInt("height"));
        return format;
    }

    public static Format fromSingleUrl(String str, String str2, String str3) {
        Format format = new Format();
        format.setAlias(str3);
        format.setExt(yb8.a(str));
        format.setDownloadUrl(str);
        if (str2 != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(HttpHeader.KEY_REFERER, str2);
            format.setHeaders(convertHeaders(hashMap));
        }
        return format;
    }

    private static long getContentLengthFromDownloadUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Uri parse = Uri.parse(str);
        if (parse.isOpaque()) {
            return -1L;
        }
        String queryParameter = parse.getQueryParameter("clen");
        if (TextUtils.isEmpty(queryParameter)) {
            return -1L;
        }
        try {
            return Long.parseLong(queryParameter);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    private static long getExpireTimeFromDownloadUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Uri parse = Uri.parse(str);
        if (parse.isOpaque()) {
            return -1L;
        }
        String queryParameter = parse.getQueryParameter("expire");
        if (TextUtils.isEmpty(queryParameter)) {
            return -1L;
        }
        try {
            return Long.parseLong(queryParameter);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static int getOrder(int i, int i2) {
        return (i * 256) + i2;
    }

    public static String turnHttpsToHttp(String str) {
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith(DOWNLOAD_HTTPS)) {
            return DOWNLOAD_HTTP + str.substring(8);
        }
        return str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAlias() {
        return this.alias;
    }

    public String getCacheUrl() {
        if (TextUtils.isEmpty(this.playUrl)) {
            return this.downloadUrl;
        }
        return this.playUrl;
    }

    public int getCodec() {
        return this.codec;
    }

    public String getCodecStandard() {
        return this.codecStandard;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public String getExt() {
        if (!TextUtils.isEmpty(this.ext)) {
            return this.ext;
        }
        return MediaUtil.q(this.mime);
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public long getFirstSecondOffset() {
        return this.firstSecondOffset;
    }

    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public int getHeight() {
        return this.height;
    }

    public String getLastModified() {
        return this.lastModified;
    }

    public String getMime() {
        if (!TextUtils.isEmpty(this.mime)) {
            return this.mime;
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(this.ext);
    }

    public int getOriginTag() {
        return this.originTag;
    }

    public String getPlayUrl() {
        return this.playUrl;
    }

    public int getQuality() {
        return this.quality;
    }

    public long getSize() {
        return this.size;
    }

    public String getTag() {
        return this.tag;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public long getTimeToLive() {
        return this.timeToLive;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isAudio() {
        if (MediaUtil.s(this.mime) == MediaUtil.MediaType.AUDIO) {
            return true;
        }
        return false;
    }

    public boolean isImage() {
        String lowerCase;
        if (MediaUtil.s(this.mime) != MediaUtil.MediaType.IMAGE) {
            Set set = MediaUtil.g;
            String str = this.ext;
            if (str == null) {
                lowerCase = null;
            } else {
                lowerCase = str.toLowerCase();
            }
            if (!set.contains(lowerCase)) {
                return false;
            }
        }
        return true;
    }

    public boolean isPlayable() {
        return this.playable;
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(getTag()) && !TextUtils.isEmpty(getMime()) && !TextUtils.isEmpty(getAlias()) && hb9.m(this.downloadUrl)) {
            return true;
        }
        return false;
    }

    public boolean isVideo() {
        if (MediaUtil.s(this.mime) == MediaUtil.MediaType.VIDEO) {
            return true;
        }
        return false;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setCodec(int i) {
        this.codec = i;
    }

    public void setCodecStandard(String str) {
        this.codecStandard = str;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
        if (this.size <= 0 && !ag4.l(str)) {
            setSize(getContentLengthFromDownloadUrl(str));
        }
        setExpireTime(getExpireTimeFromDownloadUrl(str));
    }

    public void setExpireTime(long j) {
        this.expireTime = j;
        long j2 = -1;
        if (j != -1) {
            long currentTimeMillis = j - (System.currentTimeMillis() / 1000);
            this.timeToLive = currentTimeMillis;
            if (currentTimeMillis >= 0) {
                j2 = currentTimeMillis;
            }
            this.timeToLive = j2;
        }
    }

    public void setExt(String str) {
        this.ext = str;
    }

    public void setFileSize(long j) {
        this.fileSize = j;
    }

    public void setFirstSecondOffset(long j) {
        this.firstSecondOffset = j;
    }

    public void setHeaders(Map<String, List<String>> map) {
        this.headers = map;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setLastModified(String str) {
        this.lastModified = str;
    }

    public void setMime(String str) {
        this.mime = str;
    }

    public void setOriginTag(int i) {
        this.originTag = i;
    }

    public void setPlayUrl(String str) {
        this.playUrl = str;
    }

    public void setPlayable(boolean z) {
        this.playable = z;
    }

    public void setQuality(int i) {
        this.quality = i;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Fields.ALIAS, getAlias());
            jSONObject.put(Fields.TAG, getTag());
            jSONObject.put(Fields.MIME, getMime());
            jSONObject.put(Fields.SIZE, getSize());
            jSONObject.put(Fields.PLAY_URL, getPlayUrl());
            jSONObject.put(Fields.DOWNLOAD_URL, getDownloadUrl());
            jSONObject.put(Fields.QUALITY, getQuality());
            jSONObject.put(Fields.CODEC, getCodec());
            jSONObject.put(Fields.CODEC_STANDARD, getCodecStandard());
            jSONObject.put(Fields.EXT, getExt());
            jSONObject.put(Fields.FILE_SIZE, getFileSize());
            jSONObject.put(Fields.ORIGIN_TAG, this.originTag);
            jSONObject.put(Fields.THUMBNAIL, this.thumbnail);
            Map<String, List<String>> headers = getHeaders();
            if (headers != null) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
                    JSONArray jSONArray = new JSONArray();
                    for (String str : entry.getValue()) {
                        jSONArray.put(str);
                    }
                    jSONObject2.put(entry.getKey(), jSONArray);
                }
                jSONObject.put(Fields.HEADERS, jSONObject2);
            }
            jSONObject.put(Fields.PLAYABLE, this.playable);
            jSONObject.put(Fields.LAST_MODIFIED, this.lastModified);
            jSONObject.put("width", this.width);
            jSONObject.put("height", this.height);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    @NonNull
    public String toString() {
        return "Format{alias='" + this.alias + "', tag='" + this.tag + "', originTag=" + this.originTag + ", mime='" + this.mime + "', size=" + this.size + ", fileSize=" + this.fileSize + ", playUrl='" + this.playUrl + "', downloadUrl='" + this.downloadUrl + "', expireTime=" + this.expireTime + ", timeToLive=" + this.timeToLive + ", quality=" + this.quality + ", codec=" + this.codec + ", ext='" + this.ext + "', headers=" + this.headers + ", firstSecondOffset=" + this.firstSecondOffset + ", thumbnail='" + this.thumbnail + "', playable='" + this.playable + "'}";
    }

    public void useHttpForDownload() {
        this.downloadUrl = turnHttpsToHttp(this.downloadUrl);
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.alias);
        parcel.writeString(this.tag);
        parcel.writeString(this.mime);
        parcel.writeLong(this.size);
        parcel.writeString(this.downloadUrl);
        parcel.writeString(this.playUrl);
        parcel.writeInt(this.quality);
        parcel.writeInt(this.codec);
        parcel.writeString(this.codecStandard);
        parcel.writeString(this.ext);
        parcel.writeInt(this.originTag);
        Map<String, List<String>> map = this.headers;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(map.size());
            for (Map.Entry<String, List<String>> entry : this.headers.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeStringList(entry.getValue());
            }
        }
        parcel.writeLong(this.firstSecondOffset);
        parcel.writeString(this.thumbnail);
        parcel.writeInt(this.playable ? 1 : 0);
        parcel.writeString(this.lastModified);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
    }

    /* renamed from: clone */
    public Format m77clone() throws CloneNotSupportedException {
        Format format = (Format) super.clone();
        if (this.headers != null) {
            format.headers = new HashMap(this.headers);
        }
        return format;
    }

    public int getOrder() {
        return getOrder(this.quality, this.codec);
    }

    public Format(Parcel parcel) {
        this.expireTime = -1L;
        this.timeToLive = -1L;
        this.playable = true;
        this.alias = parcel.readString();
        this.tag = parcel.readString();
        this.mime = parcel.readString();
        this.size = parcel.readLong();
        this.downloadUrl = parcel.readString();
        this.playUrl = parcel.readString();
        this.quality = parcel.readInt();
        this.codec = parcel.readInt();
        this.codecStandard = parcel.readString();
        this.ext = parcel.readString();
        this.originTag = parcel.readInt();
        int readInt = parcel.readInt();
        this.headers = new HashMap(readInt);
        for (int i = 0; i < readInt; i++) {
            this.headers.put(parcel.readString(), parcel.createStringArrayList());
        }
        this.firstSecondOffset = parcel.readLong();
        this.thumbnail = parcel.readString();
        this.playable = parcel.readInt() == 1;
        this.lastModified = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
    }

    public static Format fromSingleUrl(String str, String str2, String str3, String str4) {
        Format fromSingleUrl = fromSingleUrl(str, str2, str3);
        fromSingleUrl.setTag(str4);
        return fromSingleUrl;
    }

    public static Format fromSingleUrl(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        Format fromSingleUrl = fromSingleUrl(str, str2, str3);
        fromSingleUrl.getHeaders().put("User-Agent", Collections.singletonList(str5));
        fromSingleUrl.setExt(str4);
        fromSingleUrl.setSize(j);
        fromSingleUrl.setTag(str6);
        return fromSingleUrl;
    }
}
