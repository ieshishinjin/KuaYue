package com.lowdragmc.lowdraglib2.nodegraphtookit.model.node;

import com.lowdragmc.lowdraglib2.nodegraphtookit.model.Model;

import java.util.LinkedHashMap;
import java.util.Map;

public class PortNodeModel extends Model {
    protected final Map<String, InputPortModel> inputs = new LinkedHashMap<>();
    protected final Map<String, OutputPortModel> outputs = new LinkedHashMap<>();

    public Map<String, InputPortModel> getInputsById() { return inputs; }
    public Map<String, OutputPortModel> getOutputsById() { return outputs; }

    public PortModel addInputPort(String portId, Object type, Object constant, Object options,
                                  Object a, Object b, Object c) {
        InputPortModel port = new InputPortModel(this, portId);
        inputs.put(portId, port);
        return port;
    }

    public InputPortModel addInputPort(String portId) {
        InputPortModel port = new InputPortModel(this, portId);
        inputs.put(portId, port);
        return port;
    }

    public OutputPortModel addOutputPort(String portId) {
        OutputPortModel port = new OutputPortModel(this, portId);
        outputs.put(portId, port);
        return port;
    }
}
