package com.example.web_zy6.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Item implements Serializable {
    private Integer itemId;
    private String name;
    private String description;
    private BigDecimal price;
    private String imageUrl;
    private Integer status;
    private LocalDateTime publishTime;
    private Integer userId;

    private String publisherName;
}
