/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class807;
import org.lwjgl.opengl.GL20;

public class Class798
extends Class807 {
    private final static String field_0 = "#version 430 compatibility\nout vec2 f_Position;\nvoid main() {\nf_Position = gl_Vertex.xy;\ngl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;\ngl_FrontColor = gl_Color;\n}\n";
    private final static String field_1 = "#version 430 compatibility\nprecision highp float;\nlayout(location = 0) uniform float u_Inner;\nlayout(location = 1) uniform float u_Radius;\nlayout(location = 2) uniform float u_Feather;\nlayout(location = 3) uniform vec2 u_CenterPos;\nin vec2 f_Position;\nout vec4 fragColor;\nvoid main() {\nfloat v = length(f_Position - u_CenterPos);\nfloat a = smoothstep(u_Inner, u_Inner + u_Feather, v) * (1.0 - smoothstep(u_Radius - u_Feather, u_Radius, v));\nfragColor = gl_Color * vec4(1.0, 1.0, 1.0, a);\n}\n";

    public Class798() {
        super(field_0, field_1);
    }

    public void b(float f10, float f11) {
        GL20.glUniform1f(0, (float)(f10 - f11));
        GL20.glUniform1f(1, (float)f10);
    }

    public void a(float f10) {
        GL20.glUniform1f(2, (float)f10);
    }

    public void a(float f10, float f11) {
        GL20.glUniform2f(3, (float)f10, (float)f11);
    }
}

