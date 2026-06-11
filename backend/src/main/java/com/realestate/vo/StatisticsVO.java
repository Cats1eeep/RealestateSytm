package com.realestate.vo;

public class StatisticsVO {
    private Long totalUsers;
    private Long totalHouses;
    private Long totalFavorites;
    private Long todayNewUsers;
    private Long todayNewHouses;
    private Long pendingAuditHouses;

    public Long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(Long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public Long getTotalHouses() {
        return totalHouses;
    }

    public void setTotalHouses(Long totalHouses) {
        this.totalHouses = totalHouses;
    }

    public Long getTotalFavorites() {
        return totalFavorites;
    }

    public void setTotalFavorites(Long totalFavorites) {
        this.totalFavorites = totalFavorites;
    }

    public Long getTodayNewUsers() {
        return todayNewUsers;
    }

    public void setTodayNewUsers(Long todayNewUsers) {
        this.todayNewUsers = todayNewUsers;
    }

    public Long getTodayNewHouses() {
        return todayNewHouses;
    }

    public void setTodayNewHouses(Long todayNewHouses) {
        this.todayNewHouses = todayNewHouses;
    }

    public Long getPendingAuditHouses() {
        return pendingAuditHouses;
    }

    public void setPendingAuditHouses(Long pendingAuditHouses) {
        this.pendingAuditHouses = pendingAuditHouses;
    }
}
