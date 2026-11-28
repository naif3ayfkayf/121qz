/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.vp;
import manthe.yb_0;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LocalVariableNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public class y4
extends yb_0 {
    int k;

    public y4(int n) {
        super("");
        this.k = n;
    }

    @Override
    public void a(ClassNode classNode, MethodNode methodNode) {
        int n = 0;
        Iterator<LocalVariableNode> iterator = methodNode.localVariables.iterator();
        while (iterator.hasNext()) {
            LocalVariableNode localVariableNode = iterator.next();
            if (this.k == n) {
                this.b = localVariableNode;
                this.d = new VarInsnNode(vp.b(localVariableNode.desc), localVariableNode.index);
                this.g.add(this.d);
                this.h = new VarInsnNode(vp.d(localVariableNode.desc), localVariableNode.index);
                this.a.add(this.h);
                this.f = this.b.desc;
            }
            ++n;
        }
        return;
    }
}

