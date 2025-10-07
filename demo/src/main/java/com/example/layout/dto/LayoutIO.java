package com.example.layout.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class LayoutIO {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    public static LayoutDTO load(File f) throws Exception{
        return MAPPER.readValue(f, LayoutDTO.class);
    }
}
