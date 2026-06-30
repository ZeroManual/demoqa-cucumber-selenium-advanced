package com.demoqa.context;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScenarioContext {
    private final Map<String, Object> data = new HashMap<>();
    private final List<String> executionLog = new ArrayList<>();

    public void set(String key, Object value) {
        data.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key, Class<T> type) {
        Object value = data.get(key);
        if (value == null) {
            throw new IllegalArgumentException("No value found in ScenarioContext for key: " + key);
        }
        if (!type.isInstance(value)) {
            throw new IllegalArgumentException("Value for key '" + key + "' is not of type " + type.getSimpleName());
        }
        return (T) value;
    }

    public boolean contains(String key) {
        return data.containsKey(key);
    }

    public void addExecutionEvent(String event) {
        executionLog.add(event);
    }

    public List<String> getExecutionLog() {
        return List.copyOf(executionLog);
    }
}
