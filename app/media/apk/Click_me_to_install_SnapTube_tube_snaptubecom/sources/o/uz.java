package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.sites.extract.BackgroundWebExtractProvider;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class uz implements ba2, vz {
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    @Override // o.vz
    public void a(String str) {
        ab4.a("BackgroundWebExtractor", "onJsExtractResult jsonResult = " + str);
        try {
            PageContext b = PageContext.b(new JSONObject(str));
            String j = b.j();
            ab4.a("BackgroundWebExtractor", "onJsExtractResult url = " + j);
            if (!TextUtils.isEmpty(j)) {
                this.b.put(j, g(b));
                CountDownLatch countDownLatch = (CountDownLatch) this.a.get(j);
                ab4.a("BackgroundWebExtractor", "onJsExtractResult countDownLatch = " + countDownLatch);
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            }
        } catch (Exception unused) {
        }
    }

    public final boolean b(com.snaptube.video.videoextractor.model.PageContext pageContext) {
        boolean a = pageContext.a("is_extract_background_web_enabled", true);
        ab4.a("BackgroundWebExtractor", "isDisableExtract enable = " + a);
        return !a;
    }

    @Override // o.ba2
    public VideoInfo d(com.snaptube.video.videoextractor.model.PageContext pageContext) {
        VideoInfo videoInfo;
        if (b(pageContext)) {
            ab4.a("BackgroundWebExtractor", "disableExtract return null");
            return null;
        } else if (e(pageContext)) {
            ab4.a("BackgroundWebExtractor", "innerWebContext return null");
            return null;
        } else {
            String i = pageContext.i();
            if (TextUtils.isEmpty(i)) {
                ab4.a("BackgroundWebExtractor", "url empty");
                return null;
            }
            BackgroundWebExtractProvider.getInstance().addListener(this);
            if (!f(i)) {
                ab4.a("BackgroundWebExtractor", "extract startLoadUrl false  return null");
                return null;
            }
            try {
                CountDownLatch countDownLatch = (CountDownLatch) this.a.get(i);
                if (countDownLatch == null) {
                    countDownLatch = new CountDownLatch(1);
                }
                this.a.put(i, countDownLatch);
                ab4.a("BackgroundWebExtractor", "extract countDownLatchMap url = " + i);
                if (!countDownLatch.await(5L, TimeUnit.SECONDS)) {
                    ab4.a("BackgroundWebExtractor", "extract 等待超时 ");
                }
                this.a.remove(i);
                com.snaptube.video.videoextractor.model.PageContext pageContext2 = (com.snaptube.video.videoextractor.model.PageContext) this.b.remove(i);
                ab4.a("BackgroundWebExtractor", "extract extractResultMap get  " + pageContext2);
                if (pageContext2 == null) {
                    ab4.a("BackgroundWebExtractor", "extract extractPageContext = null return null");
                    return null;
                }
                JSONObject jSONObject = (JSONObject) pageContext2.b("videoInfo");
                if (jSONObject == null) {
                    ab4.a("BackgroundWebExtractor", "extract videoInfoJson = null return null");
                    return null;
                }
                try {
                    videoInfo = do8.d(jSONObject);
                } catch (JSONException unused) {
                    videoInfo = null;
                }
                if (!do8.f(videoInfo)) {
                    ab4.a("BackgroundWebExtractor", "extract videoInfo isValid return null");
                    return null;
                }
                videoInfo.setExtractType(getType());
                return videoInfo;
            } catch (InterruptedException unused2) {
                return null;
            }
        }
    }

    public final boolean e(com.snaptube.video.videoextractor.model.PageContext pageContext) {
        String h = pageContext.h("EXTRACT_POS");
        ab4.a("BackgroundWebExtractor", "innerWebContext pos = " + h);
        return TextUtils.equals("web", h);
    }

    public final boolean f(String str) {
        ab4.a("BackgroundWebExtractor", "startLoadUrl url = " + str);
        return gm3.d().b().d(str);
    }

    public final com.snaptube.video.videoextractor.model.PageContext g(PageContext pageContext) {
        return new com.snaptube.video.videoextractor.model.PageContext(pageContext.j(), pageContext.g());
    }

    @Override // o.ba2
    public String getType() {
        return "background_web_extract";
    }
}
