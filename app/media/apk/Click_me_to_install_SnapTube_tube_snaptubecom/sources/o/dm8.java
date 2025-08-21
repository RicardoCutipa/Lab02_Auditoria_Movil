package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class dm8 extends xw5 implements kh3 {
    public dm8(Class cls, Object obj, Map map) {
        super(cls, obj, map);
    }

    public static String h(List list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                jSONArray.put(((Format) list.get(i)).toJson());
            }
            return jSONArray.toString();
        }
        return jSONArray.toString();
    }

    private static Map i() {
        HashMap hashMap = new HashMap();
        xw5.e(hashMap, "isFormatNeedMux#Boolean", String.class);
        xw5.e(hashMap, "getMuxAudioFormat#String", String.class, String.class);
        return hashMap;
    }

    public static dm8 j(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new dm8(cls, obj, xw5.g(cls, i()));
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // o.kh3
    public Format getMuxAudioFormat(Format format, List<Format> list) {
        if (format != null && list != null && list.size() != 0) {
            try {
                String str = (String) f("getMuxAudioFormat#String", String.class, null, format.toJson().toString(), h(list));
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return Format.fromJson(new JSONObject(str));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    @Override // o.kh3
    public boolean isFormatNeedMux(Format format) {
        if (format == null) {
            return false;
        }
        try {
            return ((Boolean) f("isFormatNeedMux#Boolean", Boolean.class, Boolean.FALSE, format.toJson().toString())).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
