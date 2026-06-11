package com.realestate.dto;

import jakarta.validation.constraints.NotNull;

public class FavoriteAddDTO {
    @NotNull(message = "房源ID不能为空")
    private Long houseId;

    public Long getHouseId() {
        return houseId;
    }

    public void setHouseId(Long houseId) {
        this.houseId = houseId;
    }
}
