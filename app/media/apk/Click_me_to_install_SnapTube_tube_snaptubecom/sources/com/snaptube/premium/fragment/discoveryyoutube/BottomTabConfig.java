package com.snaptube.premium.fragment.discoveryyoutube;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Keep;
import androidx.fragment.app.Fragment;
import java.util.HashMap;
import java.util.List;
import o.rz3;
@Keep
/* loaded from: classes4.dex */
public class BottomTabConfig {
    public static final int BOTTOM_TAB_POSITION_FILE = 1;
    public static final String BOTTOM_TAB_TYPE_DOWNLOAD = "Download";
    public static final String BOTTOM_TAB_TYPE_FILE = "File";
    public static final String BOTTOM_TAB_TYPE_ME = "Me";
    public static final int FRAGMENT_INDEX_DOWNLOAD = 0;
    public static final int FRAGMENT_INDEX_FILES = 1;
    public static final int FRAGMENT_INDEX_SETTING = 2;
    private static final int ICON_STATE_NORMAL = 0;
    private static final int ICON_STATE_NORMAL_DARK = 3;
    private static final int ICON_STATE_PRESSED = 1;
    private static final int ICON_STATE_PRESSED_DARK = 2;
    private String bottomTabType;
    private String defaultTitle;
    private Pair<Integer, Integer> iconRes;
    @Deprecated
    private String iconUrl;
    private List<StateIcon> iconUrls;
    private boolean isVisible;
    private int position;
    private Class<? extends Fragment> targetClass;
    private HashMap<String, String> titles;

    @Keep
    /* loaded from: classes4.dex */
    public static class StateIcon {
        private int state;
        private String url;

        private StateIcon() {
        }
    }

    public BottomTabConfig(Class<? extends Fragment> cls, boolean z, String str, Pair<Integer, Integer> pair, String str2, int i) {
        this.isVisible = z;
        this.defaultTitle = str;
        this.iconRes = pair;
        this.bottomTabType = str2;
        this.targetClass = cls;
        this.position = i;
    }

    public static BottomTabConfig valueOf(Class<? extends Fragment> cls, String str, Pair<Integer, Integer> pair, String str2, boolean z, int i) {
        return new BottomTabConfig(cls, z, str, pair, str2, i);
    }

    public boolean equals(Object obj) {
        if ((obj instanceof BottomTabConfig) && ((BottomTabConfig) obj).bottomTabType.equals(this.bottomTabType)) {
            return true;
        }
        return false;
    }

    public String getBottomTabType() {
        return this.bottomTabType;
    }

    public String getDefaultTitle() {
        return this.defaultTitle;
    }

    public Pair<Integer, Integer> getIconDrawable() {
        return this.iconRes;
    }

    @Deprecated
    public String getIconUrl() {
        return this.iconUrl;
    }

    public List<StateIcon> getIconUrls() {
        return this.iconUrls;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
        if (r3.iconUrls.size() > 3) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getNormalIconUrl(boolean r4) {
        /*
            r3 = this;
            java.util.List<com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig$StateIcon> r0 = r3.iconUrls
            if (r0 == 0) goto L37
            int r0 = r0.size()
            if (r0 != 0) goto Lb
            goto L37
        Lb:
            if (r4 == 0) goto L17
            java.util.List<com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig$StateIcon> r4 = r3.iconUrls
            int r4 = r4.size()
            r0 = 3
            if (r4 <= r0) goto L17
            goto L18
        L17:
            r0 = 0
        L18:
            java.util.List<com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig$StateIcon> r4 = r3.iconUrls
            java.util.Iterator r4 = r4.iterator()
        L1e:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L35
            java.lang.Object r1 = r4.next()
            com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig$StateIcon r1 = (com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig.StateIcon) r1
            int r2 = com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig.StateIcon.a(r1)
            if (r2 != r0) goto L1e
            java.lang.String r4 = com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig.StateIcon.b(r1)
            return r4
        L35:
            r4 = 0
            return r4
        L37:
            java.lang.String r4 = r3.getIconUrl()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig.getNormalIconUrl(boolean):java.lang.String");
    }

    public int getPosition() {
        return this.position;
    }

    public String getPressedIconUrl(boolean z) {
        int i;
        List<StateIcon> list = this.iconUrls;
        if (list != null && list.size() != 0) {
            if (z) {
                i = 2;
            } else {
                i = 1;
            }
            for (StateIcon stateIcon : this.iconUrls) {
                if (stateIcon.state == i) {
                    return stateIcon.url;
                }
            }
        }
        return null;
    }

    public Class<? extends Fragment> getTargetClass() {
        return this.targetClass;
    }

    public String getTitle() {
        String str;
        String a = rz3.a();
        if (a != null && a.length() > 2) {
            a = a.substring(0, 2);
        }
        HashMap<String, String> hashMap = this.titles;
        if (hashMap != null) {
            str = hashMap.get(a);
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = this.defaultTitle;
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public HashMap<String, String> getTitles() {
        return this.titles;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public void setDefaultTitle(String str) {
        this.defaultTitle = str;
    }

    public void setIconDrawable(Pair<Integer, Integer> pair) {
        this.iconRes = pair;
    }

    @Deprecated
    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setIconUrls(List<StateIcon> list) {
        this.iconUrls = list;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public void setTitles(HashMap<String, String> hashMap) {
        this.titles = hashMap;
    }

    public void setVisible(boolean z) {
        this.isVisible = z;
    }

    public String toString() {
        return "BottomTabConfig{isVisible=" + this.isVisible + ", defaultTitle='" + this.defaultTitle + "', titles=" + this.titles + ", iconUrl='" + this.iconUrl + "', bottomTabType='" + this.bottomTabType + "', iconRes=" + this.iconRes + ", targetClass=" + this.targetClass + ", position=" + this.position + ", iconUrls=" + this.iconUrls + '}';
    }
}
