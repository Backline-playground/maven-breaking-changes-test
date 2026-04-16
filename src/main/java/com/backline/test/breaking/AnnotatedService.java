package com.backline.test.breaking;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.PostConstruct;

/**
 * Uses javax.annotation.* APIs.
 * These need to migrate to jakarta.annotation.* when the dependency is relocated.
 */
public class AnnotatedService {

    private String status;

    @PostConstruct
    public void init() {
        this.status = "initialized";
    }

    @Nonnull
    public String getStatus() {
        return status != null ? status : "unknown";
    }

    public String process(@Nullable String input) {
        if (input == null) {
            return "no input";
        }
        return "processed: " + input;
    }

    public static void main(String[] args) {
        AnnotatedService service = new AnnotatedService();
        service.init();
        System.out.println(service.getStatus());
        System.out.println(service.process("hello"));
    }
}
