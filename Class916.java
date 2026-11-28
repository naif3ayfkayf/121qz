/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Class916 {
    @Expose
    @SerializedName(value="id")
    private String field_0;
    @Expose
    @SerializedName(value="name")
    private String field_1;
    @Expose
    @SerializedName(value="legacy")
    private boolean field_2;

    public String b() {
        return this.field_0;
    }

    public String a() {
        return this.field_1;
    }

    public boolean c() {
        return this.field_2;
    }
}

