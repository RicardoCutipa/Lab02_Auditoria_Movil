package o;

import com.wandoujia.m3u8download.M3u8DownloadException;
import com.wandoujia.m3u8download.model.Key;
import com.wandoujia.m3u8download.model.MasterPlaylist;
import com.wandoujia.m3u8download.model.MediaPlaylist;
import com.wandoujia.m3u8download.model.MediaSegment;
import com.wandoujia.m3u8download.model.Playlist;
import com.wandoujia.m3u8download.model.VariantStream;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.StringReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes4.dex */
public class hw5 {
    public static Map a(String str) {
        Matcher matcher = Pattern.compile("[-A-Z0-9]+=((\\\".*?\\\")|(.*?))(?=,|$)").matcher(str);
        HashMap hashMap = new HashMap();
        while (matcher.find()) {
            String[] split = matcher.group().split("=");
            String str2 = split[1];
            if (str2.length() >= 2 && str2.charAt(0) == '\"' && str2.charAt(str2.length() - 1) == '\"') {
                str2 = str2.substring(1, str2.length() - 1);
            }
            hashMap.put(split[0], str2);
        }
        return hashMap;
    }

    public static VariantStream b(String str) {
        VariantStream variantStream = new VariantStream();
        Map a = a(str);
        variantStream.setCodecs((String) a.get("CODECS"));
        try {
            variantStream.setBandwidth(Integer.parseInt((String) a.get("BANDWIDTH")));
            if (a.containsKey("FRAME-RATE")) {
                variantStream.setFrameRate(Float.parseFloat((String) a.get("FRAME-RATE")));
            }
        } catch (Exception unused) {
        }
        variantStream.setResolution((String) a.get("RESOLUTION"));
        variantStream.setName((String) a.get("NAME"));
        return variantStream;
    }

    public static boolean c(String str) {
        if (str != null && str.contains("#EXTM3U") && !str.contains("#EXT-X-TARGETDURATION")) {
            return true;
        }
        return false;
    }

    public static MasterPlaylist d(String str) {
        BufferedReader bufferedReader;
        String readLine;
        BufferedReader bufferedReader2 = null;
        if (str == null) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new StringReader(str));
        } catch (Exception unused) {
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            MasterPlaylist masterPlaylist = new MasterPlaylist();
            while (true) {
                VariantStream variantStream = null;
                while (true) {
                    readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        if (readLine.startsWith("#")) {
                            if (readLine.startsWith("#EXT-X-STREAM-INF")) {
                                variantStream = b(readLine);
                            }
                        } else if (!readLine.trim().isEmpty() && variantStream != null) {
                            break;
                        }
                    } else {
                        ag4.a(bufferedReader);
                        return masterPlaylist;
                    }
                }
                variantStream.setUri(readLine);
                masterPlaylist.addVariantStream(variantStream);
            }
        } catch (Exception unused2) {
            ag4.a(bufferedReader);
            return null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            ag4.a(bufferedReader2);
            throw th;
        }
    }

    public static Playlist e(String str) {
        List<MediaSegment> mediaSegments;
        MediaSegment mediaSegment;
        BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
        VariantStream variantStream = null;
        MasterPlaylist masterPlaylist = null;
        MediaSegment mediaSegment2 = null;
        MediaPlaylist mediaPlaylist = null;
        Key key = null;
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            } else if (readLine.startsWith("#")) {
                if (readLine.startsWith("#EXT-X-STREAM-INF")) {
                    if (masterPlaylist == null) {
                        masterPlaylist = new MasterPlaylist();
                    }
                    variantStream = b(readLine);
                } else if (readLine.startsWith("#EXT-X-TARGETDURATION")) {
                    int parseInt = Integer.parseInt(readLine.split(":")[1]);
                    if (mediaPlaylist == null) {
                        mediaPlaylist = new MediaPlaylist();
                    }
                    mediaPlaylist.setTargetDuration(parseInt);
                } else if (readLine.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                    int parseInt2 = Integer.parseInt(readLine.split(":")[1]);
                    if (mediaPlaylist == null) {
                        mediaPlaylist = new MediaPlaylist();
                    }
                    mediaPlaylist.setSequence(parseInt2);
                } else if (readLine.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                    if (readLine.endsWith("VOD")) {
                        if (mediaPlaylist == null) {
                            mediaPlaylist = new MediaPlaylist();
                        }
                        mediaPlaylist.setVod(true);
                    }
                } else if (readLine.startsWith("#EXT-X-ENDLIST")) {
                    if (mediaPlaylist == null) {
                        mediaPlaylist = new MediaPlaylist();
                    }
                    mediaPlaylist.setVod(true);
                } else if (readLine.startsWith("#EXTINF")) {
                    if (mediaSegment2 == null) {
                        mediaSegment2 = new MediaSegment();
                    }
                    mediaSegment2.setDuration(Float.parseFloat(readLine.substring(readLine.indexOf(":") + 1, readLine.indexOf(RequestTimeModel.DELIMITER))));
                } else if (readLine.startsWith("#EXT-X-BYTERANGE")) {
                    if (mediaSegment2 == null) {
                        mediaSegment2 = new MediaSegment();
                    }
                    String[] split = readLine.split(":")[1].split("@");
                    if (split.length > 0) {
                        mediaSegment2.setRangeLength(Integer.parseInt(split[0]));
                    }
                    if (split.length > 1) {
                        mediaSegment2.setRangeStart(Integer.parseInt(split[1]));
                    } else {
                        if (mediaPlaylist == null) {
                            mediaSegments = null;
                        } else {
                            mediaSegments = mediaPlaylist.getMediaSegments();
                        }
                        if (mediaSegments != null && !mediaSegments.isEmpty()) {
                            mediaSegment = mediaSegments.get(mediaSegments.size() - 1);
                        } else {
                            mediaSegment = null;
                        }
                        if (mediaSegment != null) {
                            mediaSegment2.setRangeStart(mediaSegment.getRangeStart() + mediaSegment.getRangeLength());
                        } else {
                            throw new M3u8DownloadException(5, "subrange error");
                        }
                    }
                } else if (readLine.startsWith("#EXT-X-DISCONTINUITY")) {
                    if (mediaSegment2 == null) {
                        mediaSegment2 = new MediaSegment();
                    }
                    mediaSegment2.setDiscontinuity(true);
                } else if (readLine.startsWith("#EXT-X-KEY")) {
                    if (mediaSegment2 == null) {
                        mediaSegment2 = new MediaSegment();
                    }
                    Map a = a(readLine);
                    Key key2 = new Key();
                    key2.setMethod((String) a.get("METHOD"));
                    key2.setUri((String) a.get("URI"));
                    key2.setIv((String) a.get("IV"));
                    key2.setKeyformat((String) a.get("KEYFORMAT"));
                    key2.setKeyformatVersions((String) a.get("KEYFORMATVERSIONS"));
                    key = key2;
                }
            } else if (!readLine.trim().isEmpty()) {
                if (variantStream != null) {
                    variantStream.setUri(readLine);
                    masterPlaylist.addVariantStream(variantStream);
                    variantStream = null;
                } else if (mediaSegment2 != null) {
                    mediaSegment2.setUri(readLine);
                    mediaSegment2.setKey(key);
                    if (mediaPlaylist == null) {
                        mediaPlaylist = new MediaPlaylist();
                    }
                    mediaPlaylist.addMediaSegment(mediaSegment2);
                    mediaSegment2 = null;
                }
            }
        }
        if (masterPlaylist == null && mediaPlaylist == null) {
            throw new M3u8DownloadException(2, "parse Playlist error");
        }
        if (masterPlaylist == null) {
            return mediaPlaylist;
        }
        return masterPlaylist;
    }
}
