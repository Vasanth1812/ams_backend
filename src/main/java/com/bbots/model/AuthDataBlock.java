package com.bbots.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthDataBlock {
    private Long authSl;
    private int recSl;
    private String tableName;
    private String dataJson;
}
