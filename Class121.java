/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class173;
import manthe.Class916;

public class Class121
implements Class173 {
    @Expose
    @SerializedName(value="accessToken")
    private String field_0;
    @Expose
    @SerializedName(value="clientToken")
    private String field_1;
    @Expose
    @SerializedName(value="availableProfiles")
    private List<Class916> field_2;
    @Expose
    @SerializedName(value="selectedProfile")
    private Class916 field_3;
    @Expose
    @SerializedName(value="errorMessage")
    private String field_4;
    private static int field_5;

    public String d() {
        return this.field_0;
    }

    public String g() {
        return this.field_1;
    }

    public List<Class916> a() {
        return this.field_2;
    }

    public Class916 b() {
        return this.field_3;
    }

    public String h() {
        return this.field_4;
    }

    public void c() {
        this.field_4 = null;
    }

    public static void b(int n) {
        field_5 = n;
    }

    public static int e() {
        return field_5;
    }

    public static int f() {
        int n = Class121.e();
        if (n == 0) {
            return 98;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_0(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (Class121.f() != 0) {
            Class121.b(97);
        }
    }
}

