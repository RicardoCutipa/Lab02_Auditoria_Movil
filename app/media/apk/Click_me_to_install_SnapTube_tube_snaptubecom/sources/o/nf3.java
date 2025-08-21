package o;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public interface nf3 {
    nf3 a(long j);

    nf3 addAllProperties(String str);

    nf3 addAllProperties(JSONObject jSONObject);

    nf3 b(Map map);

    JSONObject build();

    long c();

    String getAction();

    String getEventName();

    Map getPropertyMap();

    void reportEvent();

    nf3 setAction(String str);

    nf3 setEventName(String str);

    nf3 setProperty(String str, Object obj);
}
