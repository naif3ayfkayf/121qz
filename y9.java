/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.vp;
import manthe.y4;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public class y9
extends y4 {
    public y9(int n, String string) {
        super(n);
        this.f = string;
    }

    @Override
    public void a(ClassNode classNode, MethodNode methodNode) {
        this.d = new VarInsnNode(vp.b(this.f), this.k);
        this.g.add(this.d);
        this.h = new VarInsnNode(vp.d(this.f), this.k);
        this.a.add(this.h);
    }
}

