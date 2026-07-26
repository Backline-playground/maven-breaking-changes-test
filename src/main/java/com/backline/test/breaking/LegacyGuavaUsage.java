package com.backline.test.breaking;

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;

import java.util.concurrent.TimeUnit;

/**
 * Uses Guava APIs that were changed/removed in later versions.
 * Objects.toStringHelper() was removed in Guava 21.0.
 * This code will break if Guava is bumped past 20.0.
 */
public class LegacyGuavaUsage {

    private final String name;
    private final int value;

    public LegacyGuavaUsage(String name, int value) {
        this.name = name;
        this.value = value;
    }

    @Override
    public String toString() {
        // Objects.toStringHelper() was removed in Guava 21.0
        // Replaced by MoreObjects.toStringHelper() in Guava 18.0+
        return MoreObjects.toStringHelper(this)
                .add("name", name)
                .add("value", value)
                .toString();
    }

    public LoadingCache<String, String> createCache() {
        return CacheBuilder.newBuilder()
                .maximumSize(100)
                .expireAfterWrite(5, TimeUnit.MINUTES)
                .build(new CacheLoader<>() {
                    @Override
                    public String load(String key) {
                        return "cached-" + key;
                    }
                });
    }

    public static void main(String[] args) throws Exception {
        LegacyGuavaUsage obj = new LegacyGuavaUsage("test", 42);
        System.out.println(obj);

        LoadingCache<String, String> cache = obj.createCache();
        System.out.println(cache.get("key1"));
    }
}
