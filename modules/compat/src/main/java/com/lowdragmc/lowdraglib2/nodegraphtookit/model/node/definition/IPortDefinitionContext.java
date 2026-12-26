package com.lowdragmc.lowdraglib2.nodegraphtookit.model.node.definition;

import com.lowdragmc.lowdraglib2.nodegraphtookit.api.type.TypeHandles;
import com.lowdragmc.lowdraglib2.nodegraphtookit.model.node.OutputPortModel;

public interface IPortDefinitionContext {
    OutputPortBuilder addOutputPort(String portId, TypeHandles type);

    interface OutputPortBuilder {
        OutputPortBuilder withDisplayName(net.minecraft.network.chat.Component name);
    }
}
