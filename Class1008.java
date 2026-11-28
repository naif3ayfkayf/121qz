/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Class1008 {
    @Expose
    @SerializedName(value="username")
    private String field_0;
    @Expose
    @SerializedName(value="hasLicense")
    private boolean field_1;
    @Expose
    @SerializedName(value="licenseType")
    private String field_2;
    @Expose
    @SerializedName(value="expires")
    private String field_3;

    public final String b() {
        return this.field_0;
    }

    public final boolean a() {
        return this.field_1;
    }

    public final String d() {
        return this.field_2;
    }

    public final String c() {
        return this.field_3;
    }
}

