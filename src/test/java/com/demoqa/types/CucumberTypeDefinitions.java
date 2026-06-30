package com.demoqa.types;

import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;

import java.util.Map;

public class CucumberTypeDefinitions {

    @ParameterType("Male|Female|Other")
    public Gender gender(String value) {
        return Gender.fromDisplayName(value);
    }

    @DataTableType
    public FormData formData(Map<String, String> row) {
        return new FormData(
                row.get("firstName"),
                row.get("lastName"),
                Gender.fromDisplayName(row.get("gender")),
                row.get("mobile"),
                row.getOrDefault("subject", "Maths"),
                row.getOrDefault("hobby", "Sports")
        );
    }
}
