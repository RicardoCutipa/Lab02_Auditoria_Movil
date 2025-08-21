package io.intercom.android.sdk.video;

import android.content.Context;
import android.content.ContextWrapper;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
/* loaded from: classes5.dex */
public class AudioServiceContext extends ContextWrapper {
    public AudioServiceContext(Context context) {
        super(context);
    }

    public static ContextWrapper preventLeakOf(Context context) {
        return new AudioServiceContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (MimeTypes.BASE_TYPE_AUDIO.equals(str)) {
            return getApplicationContext().getSystemService(str);
        }
        return super.getSystemService(str);
    }
}
