package com.hargun.bfhl.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class BfhlRequest {

    @NotNull(message = "Input data array cannot be null")
    private List<String> data;

    public BfhlRequest() {
    }

    public BfhlRequest(List<String> data) {
        this.data = data;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }

    public static BfhlRequestBuilder builder() {
        return new BfhlRequestBuilder();
    }

    public static class BfhlRequestBuilder {
        private List<String> data;

        public BfhlRequestBuilder data(List<String> data) {
            this.data = data;
            return this;
        }

        public BfhlRequest build() {
            return new BfhlRequest(data);
        }
    }
}
