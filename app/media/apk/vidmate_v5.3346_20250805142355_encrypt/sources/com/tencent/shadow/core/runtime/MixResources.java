package com.tencent.shadow.core.runtime;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import java.io.InputStream;
/* loaded from: classes.dex */
public class MixResources extends ResourcesWrapper {
    private Resources mHostResources;

    public MixResources(Resources resources, Resources resources2) {
        super(resources2);
        this.mHostResources = resources;
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public XmlResourceParser getAnimation(int i6) {
        try {
            return super.getAnimation(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getAnimation(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public boolean getBoolean(int i6) {
        try {
            return super.getBoolean(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getBoolean(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public int getColor(int i6) {
        try {
            return super.getColor(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getColor(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public ColorStateList getColorStateList(int i6) {
        try {
            return super.getColorStateList(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getColorStateList(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public float getDimension(int i6) {
        try {
            return super.getDimension(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getDimension(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public int getDimensionPixelOffset(int i6) {
        try {
            return super.getDimensionPixelOffset(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getDimensionPixelOffset(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public int getDimensionPixelSize(int i6) {
        try {
            return super.getDimensionPixelSize(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getDimensionPixelSize(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public Drawable getDrawable(int i6) {
        try {
            return super.getDrawable(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getDrawable(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public Drawable getDrawableForDensity(int i6, int i7) {
        try {
            return super.getDrawableForDensity(i6, i7);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getDrawableForDensity(i6, i7);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    @TargetApi(26)
    public Typeface getFont(int i6) {
        try {
            return super.getFont(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getFont(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public int getIdentifier(String str, String str2, String str3) {
        int identifier = super.getIdentifier(str, str2, str3);
        if (identifier == 0) {
            return this.mHostResources.getIdentifier(str, str2, str3);
        }
        return identifier;
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public int getInteger(int i6) {
        try {
            return super.getInteger(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getInteger(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public XmlResourceParser getLayout(int i6) {
        try {
            return super.getLayout(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getLayout(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public Movie getMovie(int i6) {
        try {
            return super.getMovie(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getMovie(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public String getResourceName(int i6) {
        try {
            return super.getResourceName(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getResourceName(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public String getString(int i6) {
        try {
            return super.getString(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getString(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public CharSequence getText(int i6) {
        try {
            return super.getText(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getText(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public XmlResourceParser getXml(int i6) {
        try {
            return super.getXml(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getXml(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public InputStream openRawResource(int i6) {
        try {
            return super.openRawResource(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.openRawResource(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public AssetFileDescriptor openRawResourceFd(int i6) {
        try {
            return super.openRawResourceFd(i6);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.openRawResourceFd(i6);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    @TargetApi(23)
    public int getColor(int i6, Resources.Theme theme) {
        try {
            return super.getColor(i6, theme);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getColor(i6, theme);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    @TargetApi(23)
    public ColorStateList getColorStateList(int i6, Resources.Theme theme) {
        try {
            return super.getColorStateList(i6, theme);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getColorStateList(i6, theme);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    @TargetApi(21)
    public Drawable getDrawable(int i6, Resources.Theme theme) {
        try {
            return super.getDrawable(i6, theme);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getDrawable(i6, theme);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    @TargetApi(21)
    public Drawable getDrawableForDensity(int i6, int i7, Resources.Theme theme) {
        try {
            return super.getDrawableForDensity(i6, i7, theme);
        } catch (Exception unused) {
            return this.mHostResources.getDrawableForDensity(i6, i7, theme);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public String getString(int i6, Object... objArr) {
        try {
            return super.getString(i6, objArr);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getString(i6, objArr);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public CharSequence getText(int i6, CharSequence charSequence) {
        try {
            return super.getText(i6, charSequence);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.getText(i6, charSequence);
        }
    }

    @Override // com.tencent.shadow.core.runtime.ResourcesWrapper, android.content.res.Resources
    public InputStream openRawResource(int i6, TypedValue typedValue) {
        try {
            return super.openRawResource(i6, typedValue);
        } catch (Resources.NotFoundException unused) {
            return this.mHostResources.openRawResource(i6, typedValue);
        }
    }
}
