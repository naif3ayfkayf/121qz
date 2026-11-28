/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class807;
import org.lwjgl.opengl.GL20;

public class Class788
extends Class807 {
    private final static String field_0 = "#version 430 compatibility\nout vec2 f_Position;\nvoid main() {\nf_Position = gl_Vertex.xy;\ngl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;\ngl_FrontColor = gl_Color;\n}\n";
    private final static String field_1 = "#version 430 compatibility\nprecision highp float;\nlayout(location = 0) uniform vec3 u_Radius;\nlayout(location = 1) uniform vec4 u_InnerRect;\nin vec2 f_Position;\nout vec4 fragColor;\nvoid main() {\nvec2 tl = u_InnerRect.xy - f_Position;\nvec2 br = f_Position - u_InnerRect.zw;\nvec2 dis = max(br, tl);\nfloat v = length(max(vec2(0.0), dis)) - u_Radius.x;\nfloat a = 1.0 - smoothstep(-u_Radius.y, 0.0, abs(v) - u_Radius.z);\nfragColor = gl_Color * vec4(1.0, 1.0, 1.0, a);\n}\n";

    public Class788() {
        super(field_0, field_1);
    }

    public void a(float f10, float f11, float f12, float f13) {
        GL20.glUniform4f(1, (float)f10, (float)f11, (float)f12, (float)f13);
    }

    public void a(float f10, float f11, float f12) {
        GL20.glUniform3f(0, (float)f10, (float)f11, (float)f12);
    }
}

