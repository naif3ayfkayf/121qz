/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Class1151 {
    @Expose
    @SerializedName(value="token")
    private String field_0;
    @Expose
    @SerializedName(value="password")
    private String field_1;
    @Expose
    @SerializedName(value="username")
    private String field_2;
    @Expose
    @SerializedName(value="limit")
    private boolean field_3;
    @Expose
    @SerializedName(value="skin")
    private String field_4;
    @Expose
    @SerializedName(value="info")
    private List<String> field_5;

    public String d() {
        return this.field_0;
    }

    public String c() {
        return this.field_1;
    }

    public String b() {
        return this.field_2;
    }

    public boolean e() {
        return this.field_3;
    }

    public String f() {
        return this.field_4;
    }

    public List<String> a() {
        return this.field_5;
    }
}

