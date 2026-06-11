package com.realestate.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class HouseAuditDTO {
    @NotNull(message = "房源ID不能为空")
    private Long houseId;

    @NotNull(message = "审核状态不能为空")
    @Min(value = 1, message = "审核状态值不正确")
    @Max(value = 2, message = "审核状态值不正确")
    private Integer auditStatus;

    private String rejectReason;

    public Long getHouseId() {
        return houseId;
    }

    public void setHouseId(Long houseId) {
        this.houseId = houseId;
    }

    public Integer getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(Integer auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getRejectReason() {
        return rejectReason;
    }

    public void setRejectReason(String rejectReason) {
        this.rejectReason = rejectReason;
    }
}
