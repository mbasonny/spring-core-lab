package com.sonnymba.springcorelab.web.api;

import java.util.HashMap;
import java.util.Map;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * Body of {@code POST /api/exercises/{id}/run}. Bean Validation guards the shape of the request;
 * the exercise's own {@link com.sonnymba.springcorelab.core.ParameterSpec}s validate the values.
 */
public class RunRequest {

    @NotNull
    @Size(max = 10, message = "at most 10 parameters")
    private Map<@NotBlank @Size(max = 30) String, @NotNull @Size(max = 60) String> params = new HashMap<>();

    public Map<String, String> getParams() {
        return params;
    }

    public void setParams(Map<String, String> params) {
        this.params = params;
    }
}
