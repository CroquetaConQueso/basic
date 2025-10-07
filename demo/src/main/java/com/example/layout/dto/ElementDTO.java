package com.example.layout.dto;

import java.util.List;

public class ElementDTO {
    public String id;
    public String type;
    public List<List<Double>> points; //[[x1,y1],[x2,y2]]
    public String label;
}
