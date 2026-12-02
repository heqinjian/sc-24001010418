package com.printhub.common;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
public record PageResult<T>(List<T> items,long total,long page,@JsonProperty("pageSize") long pageSize) {}
