package snap.clean.boost.fast.security.master.data;

import androidx.annotation.Keep;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001e\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\bR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(¨\u0006)"}, d2 = {"Lsnap/clean/boost/fast/security/master/data/GarbageType;", "", "Ljava/io/Serializable;", "", "stringValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getStringValue", "", "classId", "I", "getClassId", "()I", "a", "TYPE_APP_CACHE", "TYPE_AD", "TYPE_APK", "TYPE_TEMP", "TYPE_APP_CACHE_IN_SYSTEM", "TYPE_APP_FILE", "TYPE_UNKNOWN", "TYPE_UNINSTALL", "TYPE_LARGE_FILE", "TYPE_LARGE_FILE_DOCUMENT", "TYPE_LARGE_FILE_VIDEO", "TYPE_LARGE_FILE_AUDIO", "TYPE_LARGE_FILE_IMAGE", "TYPE_LARGE_FILE_APK", "TYPE_PHOTO", "TYPE_CACHE_PHOTO_JUNK", "TYPE_DUPLICATE_PHOTO_JUNK", "TYPE_SCREENSHOTS_JUNK", "TYPE_SIMILAR_PHOTO_JUNK", "TYPE_COMPRESSED_FILE", "TYPE_EMPTY_DIR", "TYPE_THUMB", "TYPE_TRASH", "TYPE_LARGE_FILE_UNKNOWN", "lib-core_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes5.dex */
public enum GarbageType implements Serializable {
    TYPE_APP_CACHE("app_cache"),
    TYPE_AD("app_log_junk"),
    TYPE_APK("apk_files"),
    TYPE_TEMP("temp_file_junk"),
    TYPE_APP_CACHE_IN_SYSTEM("system_cache"),
    TYPE_APP_FILE("app_file"),
    TYPE_UNKNOWN("unknown"),
    TYPE_UNINSTALL("uninstall"),
    TYPE_LARGE_FILE("large_file"),
    TYPE_LARGE_FILE_DOCUMENT("large_document"),
    TYPE_LARGE_FILE_VIDEO("large_video"),
    TYPE_LARGE_FILE_AUDIO("large_audio"),
    TYPE_LARGE_FILE_IMAGE("large_image"),
    TYPE_LARGE_FILE_APK("large_app_file"),
    TYPE_PHOTO("photo"),
    TYPE_CACHE_PHOTO_JUNK("cache_photo_junk"),
    TYPE_DUPLICATE_PHOTO_JUNK("duplicate_photo_junk"),
    TYPE_SCREENSHOTS_JUNK("screenshots_junk"),
    TYPE_SIMILAR_PHOTO_JUNK("similar_photo_junk"),
    TYPE_COMPRESSED_FILE("compressed_file"),
    TYPE_EMPTY_DIR("empty_dir"),
    TYPE_THUMB(Format.Fields.THUMBNAIL),
    TYPE_TRASH("trash"),
    TYPE_LARGE_FILE_UNKNOWN("unknown");
    
    private final int classId;
    @NotNull
    private final String stringValue;

    /* loaded from: classes5.dex */
    public static final class a {
        public final String a(GarbageType garbageType) {
            if (garbageType != null) {
                return garbageType.getStringValue();
            }
            return null;
        }

        public final GarbageType b(String str) {
            GarbageType[] values;
            if (str == null) {
                return null;
            }
            for (GarbageType garbageType : GarbageType.values()) {
                if (cr3.a(garbageType.getStringValue(), str)) {
                    return garbageType;
                }
            }
            return GarbageType.TYPE_UNKNOWN;
        }
    }

    GarbageType(String str) {
        this.stringValue = str;
    }

    public final int getClassId() {
        return this.classId;
    }

    @NotNull
    public final String getStringValue() {
        return this.stringValue;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.stringValue;
    }
}
